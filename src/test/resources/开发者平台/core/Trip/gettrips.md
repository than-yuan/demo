# Get Trips Stream

This endpoint will return trips that have been collected for your organization based on the time parameters passed in. Results are paginated.

<b>Rate limit:</b> 5 requests/sec (learn more about rate limits <a href="https://developers.samsara.com/docs/rate-limits" target="_blank">here</a>).

To use this endpoint, select **Read Trips** under the Trips category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>


**Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href="https://forms.gle/zkD4NCH7HjKb7mm69" target="_blank">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href="https://www.samsara.com/help" target="_blank">submit a case</a> to our support team.

# OpenAPI definition

````json
{
  "components": {
    "securitySchemes": {
      "AccessTokenHeader": {
        "type": "http",
        "scheme": "bearer"
      }
    }
  },
  "info": {
    "description": "<style type=\"text/css\">\nn {\n    padding: 1em;\n    width: 100%;\n    display: block;\n    margin: 28px 0;\n}\nn.info {\n    background-color: rgba(0, 51, 160, 0.1);\n}\nn.warning {\n    background-color: #fdf6e3;\n}\ni:before {\n    margin-right: 6px;\n}\nnh {\n    font-size: 1.5rem;\n    font-weight: 700;\n    line-height: 1.1;\n    display: block;\n}\nnb {\n    margin-top: 10px;\n    padding-left: 22px;\n    display: block;\n}\n</style>\n\n# Overview\n\n<n class=\"info\">\n<nh>\n<i class=\"fa fa-info-circle\"></i>\nSomething new!\n</nh>\n<nb>\nWelcome Samsara's new and improved API. Check out our FAQ [here](https://developers.samsara.com/docs/introducing-our-next-generation-api) to see what's changed and learn how to get started.<br>\n<br>\nWant to access the legacy API docs? You can find them [here](https://www.samsara.com/api-legacy).<br>\n<br>\n*Note: Because this is a new set of APIs, we have not transitioned all endpoints over to this standard. Endpoints that still use the legacy standards are indicated in the reference documentation. If you can't find an API that you're looking for, we encourage you to look for it in our [legacy API docs](https://www.samsara.com/api-legacy) as we continue to transition all endpoints over. Check back here for updates!*<br>\n<br>\nSubmit your feedback [here](https://forms.gle/r4bs6HQshQAvBuwv6)!\n</nb>\n</n>\n\nSamsara provides API endpoints so that you can build powerful applications and custom solutions with sensor data. Samsara has endpoints available to track and analyze sensors, vehicles, and entire fleets.\n\nThe Samsara API is a [RESTful API](https://en.wikipedia.org/wiki/Representational_state_transfer). It uses standard [HTTP](https://en.wikipedia.org/wiki/Hypertext_Transfer_Protocol) authentication, verbs, and response codes, and it returns [JSON](http://www.json.org/) response bodies. If you're familiar with what you can build with a REST API, then this will be your go-to API reference.\n\nVisit [developers.samsara.com](https://developers.samsara.com) to find getting started guides and an API overview.\n\nIf you have any questions, please visit https://samsara.com/help.\n\n## Endpoints\n\nAll our APIs can be accessed through HTTP requests to URLs like:\n\n```\nhttps://api.samsara.com/<endpoint>\n```\n\nFor EU customers, this URL will be:\n\n```\nhttps://api.eu.samsara.com/<endpoint>\n```\n\n<n class=\"warning\">\n<nh>\n<i class=\"fa fa-exclamation-circle\"></i>\nNote\n</nh>\n<nb>\nLegacy endpoints will have the URL: `https://api.samsara.com/v1/<endpoint>` or `https://api.eu.samsara.com/v1/<endpoint>`\n</nb>\n</n>\n\n## Authentication\n\nTo authenticate your API request you will need to include your secret token. You can manage your API tokens in the [Dashboard](https://cloud.samsara.com). They are visible under `Settings->Organization->API Tokens`.\n\nYour API tokens carry many privileges, so be sure to keep them secure. Do not share your secret API tokens in publicly accessible areas such as GitHub, client-side code, and so on.\n\nAuthentication to the API is performed via Bearer Token in the HTTP Authorization header. Provide your API token as the `access_token` value in an `Authorization: Bearer` header. You do not need to provide a password:\n\n```curl\nAuthorization: Bearer {access_token}\n```\n\nAll API requests must be made over [HTTPS](https://en.wikipedia.org/wiki/HTTPS). Calls made over plain HTTP or without authentication will fail.\n\n### OAuth2\nIf building an application for our marketplace, our API is accessible via. OAuth2 as well.\n\n| Type  | Value |\n| ------------- |:-------------:|\n| Security scheme      | OAuth2                                   |\n| OAuth2 Flow          | accessCode                               |\n| Authorization URL    | https://api.samsara.com/oauth2/authorize |\n| Token URL            | https://api.samsara.com/oauth2/token     |\n\n\n\n## Common Patterns\n\nYou can find more info about request methods, response codes, error codes, versioning, pagination, timestamps, and mini-objects [here](https://developers.samsara.com/docs/common-structures).\n",
    "title": "Samsara API",
    "version": "2025-10-23"
  },
  "openapi": "3.0.1",
  "paths": {
    "/trips/stream": {
      "get": {
        "description": "This endpoint will return trips that have been collected for your organization based on the time parameters passed in. Results are paginated.\n\n <b>Rate limit:</b> 5 requests/sec (learn more about rate limits <a href=\"https://developers.samsara.com/docs/rate-limits\" target=\"_blank\">here</a>).\n\nTo use this endpoint, select **Read Trips** under the Trips category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>\n \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.",
        "operationId": "getTrips",
        "parameters": [
          {
            "description": "Indicates whether or not to return expanded “asset” data",
            "in": "query",
            "name": "includeAsset",
            "schema": {
              "default": false,
              "type": "boolean"
            }
          },
          {
            "description": "Filters trips based on a specific completion status  Valid values: `inProgress`, `completed`, `all`",
            "in": "query",
            "name": "completionStatus",
            "schema": {
              "default": "all",
              "enum": [
                "inProgress",
                "completed",
                "all"
              ],
              "type": "string"
            }
          },
          {
            "description": "RFC 3339 timestamp that indicates when to begin receiving data. Value is compared against `updatedAtTime` or `tripStartTime` depending on the queryBy parameter.",
            "in": "query",
            "name": "startTime",
            "required": true,
            "schema": {
              "type": "string"
            }
          },
          {
            "description": "RFC 3339 timestamp which is compared against `updatedAtTime` or `tripStartTime` depending on the queryBy parameter. If not provided then the endpoint behaves as an unending feed of changes.",
            "in": "query",
            "name": "endTime",
            "schema": {
              "type": "string"
            }
          },
          {
            "description": "Decide which timestamp the `startTime` and `endTime` are compared to.  Valid values: `updatedAtTime`, `tripStartTime`",
            "in": "query",
            "name": "queryBy",
            "schema": {
              "default": "updatedAtTime",
              "enum": [
                "updatedAtTime",
                "tripStartTime"
              ],
              "type": "string"
            }
          },
          {
            "description": " If specified, this should be the endCursor value from the previous page of results. When present, this request will return the next page of results that occur immediately after the previous page of results.",
            "in": "query",
            "name": "after",
            "schema": {
              "type": "string"
            }
          },
          {
            "description": "Comma-separated list of asset IDs. Include up to 50 asset IDs.",
            "explode": false,
            "in": "query",
            "name": "ids",
            "required": true,
            "schema": {
              "items": {
                "type": "string"
              },
              "type": "array"
            },
            "style": "form"
          }
        ],
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "properties": {
                    "data": {
                      "description": "List of trips",
                      "items": {
                        "description": "Trip",
                        "properties": {
                          "asset": {
                            "description": "Asset that the location readings are tied to",
                            "properties": {
                              "id": {
                                "description": "Unique ID for the asset object that is reporting the location.",
                                "example": "12345",
                                "type": "string"
                              },
                              "name": {
                                "description": "Name for the asset object that is reporting the location. Only returns when `includeAsset` is set to `true`.",
                                "example": "MyAsset-1234",
                                "type": "string"
                              },
                              "type": {
                                "description": "Type for the asset object that is reporting the location. Only returns when `includeAsset` is set to `true`.  Valid values: `uncategorized`, `trailer`, `equipment`, `unpowered`, `vehicle`",
                                "enum": [
                                  "uncategorized",
                                  "trailer",
                                  "equipment",
                                  "unpowered",
                                  "vehicle"
                                ],
                                "example": "trailer",
                                "type": "string"
                              },
                              "vin": {
                                "description": "VIN for the asset object that is reporting the location. Only returns when `includeAsset` is set to `true`.",
                                "example": "1GBJ6P1B2HV112765",
                                "type": "string"
                              }
                            },
                            "required": [
                              "id"
                            ],
                            "type": "object",
                            "x-readme-ref-name": "TripAssetResponseBody"
                          },
                          "completionStatus": {
                            "description": "Trip completion status  Valid values: `inProgress`, `completed`",
                            "enum": [
                              "inProgress",
                              "completed"
                            ],
                            "example": "completed",
                            "type": "string"
                          },
                          "createdAtTime": {
                            "description": "[RFC 3339] Time the trip was created in Samsara in UTC.",
                            "example": "2024-04-16T19:08:25Z",
                            "type": "string"
                          },
                          "endLocation": {
                            "description": "Location object.",
                            "properties": {
                              "accuracyMeters": {
                                "description": "Radial accuracy of gps location in meters. This will only return if strong GPS is not available.",
                                "example": 5.801,
                                "format": "double",
                                "type": "number"
                              },
                              "address": {
                                "description": "Closest address that the GPS latitude and longitude match to.",
                                "properties": {
                                  "city": {
                                    "description": "The name of the city",
                                    "example": "New York",
                                    "type": "string"
                                  },
                                  "country": {
                                    "description": "The country",
                                    "example": "USA",
                                    "type": "string"
                                  },
                                  "neighborhood": {
                                    "description": "The name of the neighborhood if one exists",
                                    "example": "Mission District",
                                    "type": "string"
                                  },
                                  "pointOfInterest": {
                                    "description": "Point that may be of interest to the user",
                                    "example": "The Eiffel Tower",
                                    "type": "string"
                                  },
                                  "postalCode": {
                                    "description": "The zip code",
                                    "example": "10010",
                                    "type": "string"
                                  },
                                  "state": {
                                    "description": "The name of the state",
                                    "example": "New York",
                                    "type": "string"
                                  },
                                  "street": {
                                    "description": "The street name",
                                    "example": "Main Street",
                                    "type": "string"
                                  },
                                  "streetNumber": {
                                    "description": "Street number of the address",
                                    "example": "16",
                                    "type": "string"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "AddressResponseResponseBody"
                              },
                              "geofence": {
                                "description": "Closest geofence based on 1000 meter radial search.",
                                "properties": {
                                  "externalIds": {
                                    "additionalProperties": {
                                      "type": "string"
                                    },
                                    "description": "A map of external ids",
                                    "type": "object"
                                  },
                                  "id": {
                                    "description": "Unique ID of the geofence object.",
                                    "example": "12345",
                                    "type": "string"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "GeofenceResponseResponseBody"
                              },
                              "headingDegrees": {
                                "description": "Heading of the asset in degrees. May be 0 if the asset is not moving.",
                                "example": 120,
                                "format": "int64",
                                "type": "integer"
                              },
                              "latitude": {
                                "description": "Latitude of the location of the asset.",
                                "example": 37.7749,
                                "format": "double",
                                "type": "number"
                              },
                              "longitude": {
                                "description": "Longitude of the location of the asset.",
                                "example": 137.2719,
                                "format": "double",
                                "type": "number"
                              }
                            },
                            "required": [
                              "headingDegrees",
                              "latitude",
                              "longitude"
                            ],
                            "type": "object",
                            "x-readme-ref-name": "LocationResponseResponseBody"
                          },
                          "startLocation": {
                            "description": "Location object.",
                            "properties": {
                              "accuracyMeters": {
                                "description": "Radial accuracy of gps location in meters. This will only return if strong GPS is not available.",
                                "example": 5.801,
                                "format": "double",
                                "type": "number"
                              },
                              "address": {
                                "description": "Closest address that the GPS latitude and longitude match to.",
                                "properties": {
                                  "city": {
                                    "description": "The name of the city",
                                    "example": "New York",
                                    "type": "string"
                                  },
                                  "country": {
                                    "description": "The country",
                                    "example": "USA",
                                    "type": "string"
                                  },
                                  "neighborhood": {
                                    "description": "The name of the neighborhood if one exists",
                                    "example": "Mission District",
                                    "type": "string"
                                  },
                                  "pointOfInterest": {
                                    "description": "Point that may be of interest to the user",
                                    "example": "The Eiffel Tower",
                                    "type": "string"
                                  },
                                  "postalCode": {
                                    "description": "The zip code",
                                    "example": "10010",
                                    "type": "string"
                                  },
                                  "state": {
                                    "description": "The name of the state",
                                    "example": "New York",
                                    "type": "string"
                                  },
                                  "street": {
                                    "description": "The street name",
                                    "example": "Main Street",
                                    "type": "string"
                                  },
                                  "streetNumber": {
                                    "description": "Street number of the address",
                                    "example": "16",
                                    "type": "string"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "AddressResponseResponseBody"
                              },
                              "geofence": {
                                "description": "Closest geofence based on 1000 meter radial search.",
                                "properties": {
                                  "externalIds": {
                                    "additionalProperties": {
                                      "type": "string"
                                    },
                                    "description": "A map of external ids",
                                    "type": "object"
                                  },
                                  "id": {
                                    "description": "Unique ID of the geofence object.",
                                    "example": "12345",
                                    "type": "string"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "GeofenceResponseResponseBody"
                              },
                              "headingDegrees": {
                                "description": "Heading of the asset in degrees. May be 0 if the asset is not moving.",
                                "example": 120,
                                "format": "int64",
                                "type": "integer"
                              },
                              "latitude": {
                                "description": "Latitude of the location of the asset.",
                                "example": 37.7749,
                                "format": "double",
                                "type": "number"
                              },
                              "longitude": {
                                "description": "Longitude of the location of the asset.",
                                "example": 137.2719,
                                "format": "double",
                                "type": "number"
                              }
                            },
                            "required": [
                              "headingDegrees",
                              "latitude",
                              "longitude"
                            ],
                            "type": "object",
                            "x-readme-ref-name": "LocationResponseResponseBody"
                          },
                          "tripEndTime": {
                            "description": "[RFC 3339] Time the trip ended in UTC.",
                            "example": "2024-04-16T20:00:00Z",
                            "type": "string"
                          },
                          "tripStartTime": {
                            "description": "[RFC 3339] Time the trip started in UTC.",
                            "example": "2024-04-16T19:08:25Z",
                            "type": "string"
                          },
                          "updatedAtTime": {
                            "description": "[RFC 3339] Time the trip was updated in Samsara in UTC. Valid updates are when `endTime` populates or `completionStatus` changes values.",
                            "example": "2024-04-16T19:08:25Z",
                            "type": "string"
                          }
                        },
                        "required": [
                          "asset",
                          "completionStatus",
                          "createdAtTime",
                          "startLocation",
                          "tripStartTime",
                          "updatedAtTime"
                        ],
                        "type": "object",
                        "x-readme-ref-name": "TripResponseBody"
                      },
                      "type": "array"
                    },
                    "pagination": {
                      "description": "Pagination parameters.",
                      "properties": {
                        "endCursor": {
                          "description": "Cursor identifier representing the last element in the response. This value should be used in conjunction with a subsequent request's 'after' query parameter. This may be an empty string if there are no more pages left to view.",
                          "example": "MjkY",
                          "type": "string"
                        },
                        "hasNextPage": {
                          "description": "True if there are more pages of results immediately available after this endCursor.",
                          "example": true,
                          "type": "boolean"
                        }
                      },
                      "required": [
                        "endCursor",
                        "hasNextPage"
                      ],
                      "type": "object",
                      "x-readme-ref-name": "GoaPaginationResponseResponseBody"
                    }
                  },
                  "required": [
                    "data",
                    "pagination"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsResponseBody"
                }
              }
            },
            "description": "OK response."
          },
          "401": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Unauthorized",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Invalid token.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsUnauthorizedErrorResponseBody"
                }
              }
            },
            "description": "Unauthorized response."
          },
          "404": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Resource not found",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Object not found.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsNotFoundErrorResponseBody"
                }
              }
            },
            "description": "Not Found response."
          },
          "405": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Method not allowed",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "DELETE not allowed on /endpoint.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsMethodNotAllowedErrorResponseBody"
                }
              }
            },
            "description": "Method Not Allowed response."
          },
          "429": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Too many requests",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Exceeded rate limit.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsTooManyRequestsErrorResponseBody"
                }
              }
            },
            "description": "Too Many Requests response."
          },
          "500": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "An internal server error occurred",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Failed to execute GraphQL query.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsInternalServerErrorResponseBody"
                }
              }
            },
            "description": "Internal Server Error response."
          },
          "501": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Requested endpoint is not yet implemented",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Not implemented.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsNotImplementedErrorResponseBody"
                }
              }
            },
            "description": "Not Implemented response."
          },
          "502": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Bad Gateway",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "rpc error: code = Unknown desc = connection refused",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsBadGatewayErrorResponseBody"
                }
              }
            },
            "description": "Bad Gateway response."
          },
          "503": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Service unavailable",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "context deadline exceeded",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsServiceUnavailableErrorResponseBody"
                }
              }
            },
            "description": "Service Unavailable response."
          },
          "504": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Gateway timeout",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "context deadline exceeded",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsGatewayTimeoutErrorResponseBody"
                }
              }
            },
            "description": "Gateway Timeout response."
          },
          "default": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Bad Request parameters",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Invalid value for parameter.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "TripsGetTripsBadRequestErrorResponseBody"
                }
              }
            },
            "description": "Bad Request response."
          }
        },
        "summary": "Get Trips Stream",
        "tags": [
          "Trips"
        ]
      }
    }
  },
  "security": [
    {
      "AccessTokenHeader": []
    }
  ],
  "servers": [
    {
      "url": "https://api.samsara.com"
    },
    {
      "url": "https://api.eu.samsara.com"
    },
    {
      "url": "https://api.ca.samsara.com"
    }
  ],
  "tags": [
    {
      "name": "Trips"
    }
  ],
  "x-original-swagger-version": "2.0"
}
````
