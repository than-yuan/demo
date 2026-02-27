# Update an address

Update a specific address.

**Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href="https://forms.gle/zkD4NCH7HjKb7mm69" target="_blank">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href="https://www.samsara.com/help" target="_blank">submit a case</a> to our support team.

To use this endpoint, select **Write Addresses** under the Addresses category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>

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
    "/addresses/{id}": {
      "patch": {
        "description": "Update a specific address. \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.\n\nTo use this endpoint, select **Write Addresses** under the Addresses category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>",
        "operationId": "updateAddress",
        "parameters": [
          {
            "description": "ID of the Address. This can either be the Samsara-provided ID or an external ID. External IDs are customer-specified key-value pairs created in the POST or PATCH requests of this resource. To specify an external ID as part of a path parameter, use the following format: `key:value`. For example, `crmId:abc123`",
            "in": "path",
            "name": "id",
            "required": true,
            "schema": {
              "type": "string"
            }
          }
        ],
        "requestBody": {
          "content": {
            "application/json": {
              "schema": {
                "description": "A request body to update an Address.",
                "properties": {
                  "addressTypes": {
                    "description": "Reporting location type associated with the address (used for ELD reporting purposes). Valid values: `yard`, `shortHaul`, `workforceSite`, `riskZone`, `industrialSite`, `alertsOnly`, `agricultureSource`, `avoidanceZone`, `knownGPSJammingZone`, `authorizedZone`, `unauthorizedZone`.",
                    "items": {
                      "enum": [
                        "yard",
                        "shortHaul",
                        "workforceSite",
                        "riskZone",
                        "industrialSite",
                        "alertsOnly",
                        "agricultureSource",
                        "avoidanceZone",
                        "knownGPSJammingZone",
                        "authorizedZone",
                        "unauthorizedZone"
                      ],
                      "example": "yard",
                      "type": "string"
                    },
                    "type": "array"
                  },
                  "contactIds": {
                    "description": "An array of Contact IDs associated with this Address.",
                    "items": {
                      "example": "22408",
                      "type": "string"
                    },
                    "type": "array"
                  },
                  "externalIds": {
                    "additionalProperties": {
                      "type": "string"
                    },
                    "description": "The [external IDs](https://developers.samsara.com/docs/external-ids) for the given object.",
                    "example": {
                      "maintenanceId": "250020",
                      "payrollId": "ABFS18600"
                    },
                    "type": "object"
                  },
                  "formattedAddress": {
                    "description": "The full street address for this address/geofence, as it might be recognized by Google Maps.",
                    "example": "350 Rhode Island St, San Francisco, CA",
                    "maxLength": 1024,
                    "type": "string"
                  },
                  "geofence": {
                    "description": "The geofence that defines this address and its bounds. This can either be a circle or a polygon, but not both.",
                    "properties": {
                      "circle": {
                        "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                        "properties": {
                          "latitude": {
                            "description": "Latitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                            "example": 37.765363,
                            "format": "double",
                            "type": "number"
                          },
                          "longitude": {
                            "description": "Longitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                            "example": -122.4029238,
                            "format": "double",
                            "type": "number"
                          },
                          "radiusMeters": {
                            "description": "The radius of the circular geofence in meters.",
                            "example": 25,
                            "format": "int64",
                            "type": "integer"
                          }
                        },
                        "required": [
                          "radiusMeters"
                        ],
                        "type": "object",
                        "x-readme-ref-name": "AddressGeofence_circle"
                      },
                      "polygon": {
                        "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                        "properties": {
                          "vertices": {
                            "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                            "example": [
                              {
                                "latitude": 37.765363,
                                "longitude": -122.403098
                              },
                              {
                                "latitude": 38.765363,
                                "longitude": -122.403098
                              },
                              {
                                "latitude": 37.765363,
                                "longitude": -123.403098
                              }
                            ],
                            "items": {
                              "properties": {
                                "latitude": {
                                  "description": "The latitude of a geofence vertex in decimal degrees.",
                                  "format": "double",
                                  "type": "number"
                                },
                                "longitude": {
                                  "description": "The longitude of a geofence vertex in decimal degrees.",
                                  "format": "double",
                                  "type": "number"
                                }
                              },
                              "required": [
                                "latitude",
                                "longitude"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "AddressGeofence_polygon_vertices"
                            },
                            "maxItems": 40,
                            "minItems": 3,
                            "type": "array"
                          }
                        },
                        "required": [
                          "vertices"
                        ],
                        "type": "object",
                        "x-readme-ref-name": "AddressGeofence_polygon"
                      },
                      "settings": {
                        "description": "Information about a geofence's settings.",
                        "properties": {
                          "showAddresses": {
                            "description": "If this property is set to true, then underlying geofence addresses will be shown in reports instead of a geofence's name.",
                            "example": false,
                            "type": "boolean"
                          }
                        },
                        "type": "object",
                        "x-readme-ref-name": "AddressGeofence_settings"
                      }
                    },
                    "type": "object",
                    "x-readme-ref-name": "UpdateAddressRequest_geofence"
                  },
                  "latitude": {
                    "description": "Latitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                    "example": 37.765363,
                    "format": "double",
                    "type": "number"
                  },
                  "longitude": {
                    "description": "Longitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                    "example": -122.4029238,
                    "format": "double",
                    "type": "number"
                  },
                  "name": {
                    "description": "Name of the address.",
                    "example": "Samsara HQ",
                    "maxLength": 255,
                    "type": "string"
                  },
                  "notes": {
                    "description": "Notes about the address.",
                    "example": "Hours of operation: 8am - 6pm; Truck entrance on the Rhode Island street side.",
                    "maxLength": 280,
                    "type": "string"
                  },
                  "tagIds": {
                    "description": "An array of IDs of tags to associate with this address.",
                    "items": {
                      "example": "3914",
                      "type": "string"
                    },
                    "type": "array"
                  }
                },
                "type": "object",
                "x-readme-ref-name": "UpdateAddressRequest"
              }
            }
          },
          "description": "The address fields to update.",
          "required": true
        },
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "An Address response body.",
                  "properties": {
                    "data": {
                      "description": "An Address object.",
                      "properties": {
                        "addressTypes": {
                          "description": "Reporting location type associated with the address (used for ELD reporting purposes). Valid values: `yard`, `shortHaul`, `workforceSite`, `riskZone`, `industrialSite`, `alertsOnly`, `agricultureSource`, `avoidanceZone`, `knownGPSJammingZone`, `authorizedZone`, `unauthorizedZone`.",
                          "items": {
                            "enum": [
                              "yard",
                              "shortHaul",
                              "workforceSite",
                              "riskZone",
                              "industrialSite",
                              "alertsOnly",
                              "agricultureSource",
                              "avoidanceZone",
                              "knownGPSJammingZone",
                              "authorizedZone",
                              "unauthorizedZone"
                            ],
                            "example": "yard",
                            "type": "string"
                          },
                          "type": "array"
                        },
                        "contacts": {
                          "description": "An array Contact mini-objects that are associated the Address.",
                          "items": {
                            "description": "A minified contact object",
                            "properties": {
                              "firstName": {
                                "description": "First name of the contact.",
                                "example": "Jane",
                                "type": "string"
                              },
                              "id": {
                                "description": "ID of the contact.",
                                "example": "22408",
                                "type": "string"
                              },
                              "lastName": {
                                "description": "Last name of the contact.",
                                "example": "Jones",
                                "type": "string"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "contactTinyResponse"
                          },
                          "type": "array"
                        },
                        "createdAtTime": {
                          "description": "The date and time this address was created in RFC 3339 format.",
                          "example": "2019-05-18T20:27:35Z",
                          "format": "date-time",
                          "type": "string"
                        },
                        "externalIds": {
                          "description": "The [external IDs](https://developers.samsara.com/docs/external-ids) for the given object.",
                          "example": {
                            "maintenanceId": "250020",
                            "payrollId": "ABFS18600"
                          },
                          "properties": {},
                          "type": "object"
                        },
                        "formattedAddress": {
                          "description": "The full street address for this address/geofence, as it might be recognized by Google Maps.",
                          "example": "350 Rhode Island St, San Francisco, CA",
                          "maxLength": 1024,
                          "type": "string"
                        },
                        "geofence": {
                          "description": "The geofence that defines this address and its bounds. This can either be a circle or a polygon, but not both.",
                          "properties": {
                            "circle": {
                              "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                              "properties": {
                                "latitude": {
                                  "description": "Latitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                                  "example": 37.765363,
                                  "format": "double",
                                  "type": "number"
                                },
                                "longitude": {
                                  "description": "Longitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                                  "example": -122.4029238,
                                  "format": "double",
                                  "type": "number"
                                },
                                "radiusMeters": {
                                  "description": "The radius of the circular geofence in meters.",
                                  "example": 25,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "radiusMeters"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "AddressGeofence_circle"
                            },
                            "polygon": {
                              "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                              "properties": {
                                "vertices": {
                                  "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                  "example": [
                                    {
                                      "latitude": 37.765363,
                                      "longitude": -122.403098
                                    },
                                    {
                                      "latitude": 38.765363,
                                      "longitude": -122.403098
                                    },
                                    {
                                      "latitude": 37.765363,
                                      "longitude": -123.403098
                                    }
                                  ],
                                  "items": {
                                    "properties": {
                                      "latitude": {
                                        "description": "The latitude of a geofence vertex in decimal degrees.",
                                        "format": "double",
                                        "type": "number"
                                      },
                                      "longitude": {
                                        "description": "The longitude of a geofence vertex in decimal degrees.",
                                        "format": "double",
                                        "type": "number"
                                      }
                                    },
                                    "required": [
                                      "latitude",
                                      "longitude"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "AddressGeofence_polygon_vertices"
                                  },
                                  "maxItems": 40,
                                  "minItems": 3,
                                  "type": "array"
                                }
                              },
                              "required": [
                                "vertices"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "AddressGeofence_polygon"
                            },
                            "settings": {
                              "description": "Information about a geofence's settings.",
                              "properties": {
                                "showAddresses": {
                                  "description": "If this property is set to true, then underlying geofence addresses will be shown in reports instead of a geofence's name.",
                                  "example": false,
                                  "type": "boolean"
                                }
                              },
                              "type": "object",
                              "x-readme-ref-name": "AddressGeofence_settings"
                            }
                          },
                          "type": "object",
                          "x-readme-ref-name": "AddressGeofence"
                        },
                        "id": {
                          "description": "ID of the Address.",
                          "example": "22408",
                          "type": "string"
                        },
                        "latitude": {
                          "description": "Latitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                          "example": 37.765363,
                          "format": "double",
                          "type": "number"
                        },
                        "longitude": {
                          "description": "Longitude of the address. Will be geocoded from `formattedAddress` if not provided.",
                          "example": -122.4029238,
                          "format": "double",
                          "type": "number"
                        },
                        "name": {
                          "description": "Name of the address.",
                          "example": "Samsara HQ",
                          "maxLength": 255,
                          "type": "string"
                        },
                        "notes": {
                          "description": "Notes about the address.",
                          "example": "Hours of operation: 8am - 6pm; Truck entrance on the Rhode Island street side.",
                          "maxLength": 280,
                          "type": "string"
                        },
                        "tags": {
                          "description": "An array of all tag mini-objects that are associated with the given address entry.",
                          "items": {
                            "description": "A minified tag object",
                            "properties": {
                              "id": {
                                "description": "ID of the tag.",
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
                            "type": "object",
                            "x-readme-ref-name": "tagTinyResponse"
                          },
                          "type": "array"
                        }
                      },
                      "required": [
                        "formattedAddress",
                        "geofence",
                        "id",
                        "name"
                      ],
                      "type": "object",
                      "x-readme-ref-name": "Address"
                    }
                  },
                  "required": [
                    "data"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "AddressResponse"
                }
              }
            },
            "description": "Updated address object with ID."
          },
          "default": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Error response",
                  "properties": {
                    "message": {
                      "description": "The message of the error.",
                      "example": "An error has occurred.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The ID of the request.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "type": "object",
                  "x-readme-ref-name": "standardErrorResponse"
                }
              }
            },
            "description": "Error response"
          }
        },
        "summary": "Update an address",
        "tags": [
          "Addresses"
        ],
        "x-codegen-request-body-name": "address"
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
      "name": "Addresses"
    }
  ],
  "x-original-swagger-version": "2.0"
}
````
