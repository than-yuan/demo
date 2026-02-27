# Create Live Sharing Link

Create Live Sharing Link.

<b>Rate limit:</b> 100 requests/min (learn more about rate limits <a href="https://developers.samsara.com/docs/rate-limits" target="_blank">here</a>).

To use this endpoint, select **Write Live Sharing Links** under the Driver Workflow category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>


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
    "/live-shares": {
      "post": {
        "description": "Create Live Sharing Link.\n\n <b>Rate limit:</b> 100 requests/min (learn more about rate limits <a href=\"https://developers.samsara.com/docs/rate-limits\" target=\"_blank\">here</a>).\n\nTo use this endpoint, select **Write Live Sharing Links** under the Driver Workflow category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>\n \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.",
        "operationId": "createLiveSharingLink",
        "requestBody": {
          "content": {
            "application/json": {
              "schema": {
                "properties": {
                  "assetsLocationLinkConfig": {
                    "description": "Configuration details specific to the 'By Asset' Live Sharing Link.",
                    "properties": {
                      "assetId": {
                        "description": "Unique assets ID that Live Sharing Link will show.",
                        "example": "1234",
                        "type": "string"
                      },
                      "location": {
                        "description": "Location object that indicates what address information (destination point and/or ETA) will be shown by Live Sharing Link.",
                        "properties": {
                          "formattedAddress": {
                            "description": "Formatted address of a location",
                            "example": "1990 Alameda Street, San Francisco, CA 94103",
                            "type": "string"
                          },
                          "latitude": {
                            "description": "Latitude of a location",
                            "example": 37.456345,
                            "format": "double",
                            "type": "number"
                          },
                          "longitude": {
                            "description": "Longitude of a location",
                            "example": 34.5633749,
                            "format": "double",
                            "type": "number"
                          },
                          "name": {
                            "description": "Name of a location",
                            "example": "Suburbs",
                            "type": "string"
                          }
                        },
                        "required": [
                          "formattedAddress",
                          "latitude",
                          "longitude",
                          "name"
                        ],
                        "type": "object",
                        "x-readme-ref-name": "AssetsLocationLinkConfigAddressDetailsObject"
                      },
                      "tagIds": {
                        "description": "Array of tag IDs to filter data by.",
                        "example": [
                          "48923049",
                          "198349"
                        ],
                        "items": {
                          "description": "Tag IDs.",
                          "example": "198349",
                          "type": "string"
                        },
                        "type": "array"
                      }
                    },
                    "type": "object",
                    "x-readme-ref-name": "AssetsLocationLinkRequestConfigObject"
                  },
                  "assetsNearLocationLinkConfig": {
                    "description": "Configuration details specific to the 'By Location' Live Sharing Link.",
                    "properties": {
                      "addressId": {
                        "description": "ID of the address. Can be either a unique Samsara ID or an external ID for the address.",
                        "example": "1234",
                        "type": "string"
                      }
                    },
                    "required": [
                      "addressId"
                    ],
                    "type": "object",
                    "x-readme-ref-name": "AssetsNearLocationLinkConfigObject"
                  },
                  "assetsOnRouteLinkConfig": {
                    "description": "Configuration details specific to the 'By Recurring Route' Live Sharing Link.",
                    "properties": {
                      "recurringRouteId": {
                        "description": "Samsara ID of the recurring route.",
                        "example": "1234",
                        "type": "string"
                      }
                    },
                    "required": [
                      "recurringRouteId"
                    ],
                    "type": "object",
                    "x-readme-ref-name": "AssetsOnRouteLinkConfigObject"
                  },
                  "description": {
                    "description": "Description for the Live Sharing Link (not applicable for 'assetsOnRoute' type).",
                    "example": "Sample description",
                    "maxLength": 255,
                    "type": "string"
                  },
                  "expiresAtTime": {
                    "description": "Date that this link expires in RFC 3339 format. Can't be set in the past. If not provided then link will never expire.",
                    "example": "2020-01-27T07:06:25Z",
                    "type": "string"
                  },
                  "name": {
                    "description": "Name of the Live Sharing Link.",
                    "example": "Example Live Sharing Link name",
                    "maxLength": 255,
                    "type": "string"
                  },
                  "type": {
                    "description": "Type of the Live Sharing Link. This field specifies which one of '<type>LinkConfig' objects will be used to configure the sharing link.  Valid values: `assetsLocation`, `assetsNearLocation`, `assetsOnRoute`",
                    "enum": [
                      "assetsLocation",
                      "assetsNearLocation",
                      "assetsOnRoute"
                    ],
                    "example": "assetsLocation",
                    "type": "string"
                  }
                },
                "required": [
                  "name",
                  "type"
                ],
                "type": "object",
                "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkRequestBody"
              }
            }
          },
          "required": true
        },
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "properties": {
                    "data": {
                      "description": "Live Sharing Link object",
                      "properties": {
                        "assetsLocationLinkConfig": {
                          "description": "Configuration details specific to the 'By Asset' Live Sharing Link.",
                          "properties": {
                            "assetId": {
                              "description": "Unique assets ID that Live Sharing Link will show.",
                              "example": "1234",
                              "type": "string"
                            },
                            "location": {
                              "description": "Location object that indicates what address information (destination point and/or ETA) will be shown by Live Sharing Link.",
                              "properties": {
                                "formattedAddress": {
                                  "description": "Formatted address of a location",
                                  "example": "1990 Alameda Street, San Francisco, CA 94103",
                                  "type": "string"
                                },
                                "latitude": {
                                  "description": "Latitude of a location",
                                  "example": 37.456345,
                                  "format": "double",
                                  "type": "number"
                                },
                                "longitude": {
                                  "description": "Longitude of a location",
                                  "example": 34.5633749,
                                  "format": "double",
                                  "type": "number"
                                },
                                "name": {
                                  "description": "Name of a location",
                                  "example": "Suburbs",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "formattedAddress",
                                "latitude",
                                "longitude",
                                "name"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "AssetsLocationLinkConfigAddressDetailsObjectResponseBody"
                            },
                            "tags": {
                              "description": "The list of [tags](https://kb.samsara.com/hc/en-us/articles/360026674631-Using-Tags-and-Tag-Nesting) associated with assets for Live Sharing Link. Only populated if the link is configured for by tags instead of by asset ID.",
                              "items": {
                                "description": "A minified tag object",
                                "properties": {
                                  "id": {
                                    "description": "ID of the tag",
                                    "example": "3914",
                                    "type": "string"
                                  },
                                  "name": {
                                    "description": "Name of the tag.",
                                    "example": "East Coast",
                                    "type": "string"
                                  },
                                  "parentTagId": {
                                    "description": "If this tag is part a hierarchical tag tree, this is the ID of the parent tag, otherwise this will be omitted.",
                                    "example": "4815",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "id",
                                  "name"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "GoaTagTinyResponseResponseBody"
                              },
                              "type": "array"
                            }
                          },
                          "type": "object",
                          "x-readme-ref-name": "AssetsLocationLinkResponseConfigObjectResponseBody"
                        },
                        "assetsNearLocationLinkConfig": {
                          "description": "Configuration details specific to the 'By Location' Live Sharing Link.",
                          "properties": {
                            "addressId": {
                              "description": "ID of the address. Can be either a unique Samsara ID or an external ID for the address.",
                              "example": "1234",
                              "type": "string"
                            }
                          },
                          "required": [
                            "addressId"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "AssetsNearLocationLinkConfigObjectResponseBody"
                        },
                        "assetsOnRouteLinkConfig": {
                          "description": "Configuration details specific to the 'By Recurring Route' Live Sharing Link.",
                          "properties": {
                            "recurringRouteId": {
                              "description": "Samsara ID of the recurring route.",
                              "example": "1234",
                              "type": "string"
                            }
                          },
                          "required": [
                            "recurringRouteId"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "AssetsOnRouteLinkConfigObjectResponseBody"
                        },
                        "description": {
                          "description": "Description for the Live Sharing Link (not applicable for 'assetsOnRoute' type).",
                          "example": "Sample description",
                          "maxLength": 255,
                          "type": "string"
                        },
                        "expiresAtTime": {
                          "description": "Date that this link expires, in RFC 3339 format.",
                          "example": "2020-01-27T07:06:25Z",
                          "type": "string"
                        },
                        "id": {
                          "description": "Unique identifier for the Live Sharing Link.",
                          "example": "leesdwqjx42dkvp86so",
                          "type": "string"
                        },
                        "liveSharingUrl": {
                          "description": "The shareable URL of the vehicle's location.",
                          "example": "https://cloud.samsara.com/o/123456/fleet/viewer/address/7hf4lnu455wep22rtun",
                          "type": "string"
                        },
                        "name": {
                          "description": "Name of the Live Sharing Link.",
                          "example": "Example Live Sharing Link name",
                          "maxLength": 255,
                          "type": "string"
                        },
                        "type": {
                          "description": "Type of the Live Sharing Link.  Valid values: `assetsLocation`, `assetsNearLocation`, `assetsOnRoute`",
                          "enum": [
                            "assetsLocation",
                            "assetsNearLocation",
                            "assetsOnRoute"
                          ],
                          "example": "assetsLocation",
                          "type": "string"
                        }
                      },
                      "required": [
                        "id",
                        "liveSharingUrl",
                        "name",
                        "type"
                      ],
                      "type": "object",
                      "x-readme-ref-name": "LiveSharingLinkFullResponseObjectResponseBody"
                    }
                  },
                  "required": [
                    "data"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkUnauthorizedErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkNotFoundErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkMethodNotAllowedErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkTooManyRequestsErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkInternalServerErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkNotImplementedErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkBadGatewayErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkServiceUnavailableErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkGatewayTimeoutErrorResponseBody"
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
                  "x-readme-ref-name": "LiveSharingLinksCreateLiveSharingLinkBadRequestErrorResponseBody"
                }
              }
            },
            "description": "Bad Request response."
          }
        },
        "summary": "Create Live Sharing Link",
        "tags": [
          "Live Sharing Links"
        ],
        "x-codegen-request-body-name": "CreateLiveSharingLinkRequestBody"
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
  "x-original-swagger-version": "2.0"
}
````
