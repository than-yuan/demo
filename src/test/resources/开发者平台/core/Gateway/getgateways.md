# List all gateways

List all gateways

<b>Rate limit:</b> 5 requests/sec (learn more about rate limits <a href="https://developers.samsara.com/docs/rate-limits" target="_blank">here</a>).

To use this endpoint, select **Read Gateways** under the Setup & Administration category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>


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
    "/gateways": {
      "get": {
        "description": "List all gateways\n\n <b>Rate limit:</b> 5 requests/sec (learn more about rate limits <a href=\"https://developers.samsara.com/docs/rate-limits\" target=\"_blank\">here</a>).\n\nTo use this endpoint, select **Read Gateways** under the Setup & Administration category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>\n \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.",
        "operationId": "getGateways",
        "parameters": [
          {
            "description": "Filter by a comma separated list of gateway models.",
            "explode": false,
            "in": "query",
            "name": "models",
            "schema": {
              "items": {
                "type": "string"
              },
              "type": "array"
            },
            "style": "form"
          },
          {
            "description": " If specified, this should be the endCursor value from the previous page of results. When present, this request will return the next page of results that occur immediately after the previous page of results.",
            "in": "query",
            "name": "after",
            "schema": {
              "type": "string"
            }
          }
        ],
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "properties": {
                    "data": {
                      "description": "Activated gateways",
                      "items": {
                        "properties": {
                          "accessoryDevices": {
                            "description": "Accessory devices on gateway",
                            "items": {
                              "description": "An object containing information about an accessory connected to the VG.",
                              "properties": {
                                "model": {
                                  "description": "Product model name of the device",
                                  "example": "EM11",
                                  "type": "string"
                                },
                                "serial": {
                                  "description": "The serial number of the accessory device.",
                                  "example": "ABCD-123-EFG",
                                  "type": "string"
                                }
                              },
                              "type": "object",
                              "x-readme-ref-name": "AccessoryResponseObjectResponseBody"
                            },
                            "type": "array"
                          },
                          "asset": {
                            "description": "An object containing information about the asset the gateway is installed on",
                            "properties": {
                              "externalIds": {
                                "additionalProperties": {
                                  "type": "string"
                                },
                                "description": "A map of external ids",
                                "type": "object"
                              },
                              "id": {
                                "description": "The unique Samsara ID of the asset where the gateway is installed. This is automatically generated when the asset is created and cannot be changed. Use this ID on PATCH vehicle, equipment, or trailer endpoints to update the asset",
                                "example": "8393848111",
                                "type": "string"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "GatewayAssetResponseObjectResponseBody"
                          },
                          "connectionStatus": {
                            "description": "An objecting containing information about the connectivity status of the gateway",
                            "properties": {
                              "healthStatus": {
                                "description": "The most recent health status of the gateway.  Valid values: `Status Not Set`, `Connected`, `Not Installed`, `Power Source Off - Active Vehicle`, `Power Source Off - Inactive Vehicle`, `Weak Cellular Signal`, `Requires Investigation`, `Requires Charge`, `Unsupported Product`, `Low Battery. Replace Device.`, `Low Vehicle Battery`, `Unplugged`, `Low Charging State`, `Vehicle Off`, `Weak GPS Signal`, `Low Gateway Battery`, `Low Gateway Battery (AG24)`, `Low Gateway Battery (AG45)`, `Low Gateway Battery (AG26)`, `Low Gateway Battery (AG46)`, `Low Gateway Battery (AG46-P)`, `Temporarily Offline`, `Prolonged Offline`, `Recently Offline`, `Replacement Required`, `Status Unknown`",
                                "enum": [
                                  "Status Not Set",
                                  "Connected",
                                  "Not Installed",
                                  "Power Source Off - Active Vehicle",
                                  "Power Source Off - Inactive Vehicle",
                                  "Weak Cellular Signal",
                                  "Requires Investigation",
                                  "Requires Charge",
                                  "Unsupported Product",
                                  "Low Battery. Replace Device.",
                                  "Low Vehicle Battery",
                                  "Unplugged",
                                  "Low Charging State",
                                  "Vehicle Off",
                                  "Weak GPS Signal",
                                  "Low Gateway Battery",
                                  "Low Gateway Battery (AG24)",
                                  "Low Gateway Battery (AG45)",
                                  "Low Gateway Battery (AG26)",
                                  "Low Gateway Battery (AG46)",
                                  "Low Gateway Battery (AG46-P)",
                                  "Temporarily Offline",
                                  "Prolonged Offline",
                                  "Recently Offline",
                                  "Replacement Required",
                                  "Status Unknown"
                                ],
                                "example": "Not Installed",
                                "type": "string"
                              },
                              "lastConnected": {
                                "description": "The last time the gateway was connected in RFC 3339 format. Millisecond precision and timezones are supported. (Examples: 2019-06-13T19:08:25Z, 2019-06-13T19:08:25.455Z, OR 2015-09-15T14:00:12-04:00).",
                                "example": "2019-06-13T19:08:25Z",
                                "type": "string"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "ConnectionStatusResponseObjectResponseBody"
                          },
                          "dataUsageLast30Days": {
                            "description": "An object containing information about the gateway data usage in mb for the last 30 days.",
                            "properties": {
                              "cellularDataUsageBytes": {
                                "description": "Celluar data usage in bytes.",
                                "example": 9113941723943371000,
                                "format": "int64",
                                "type": "integer"
                              },
                              "hotspotUsageBytes": {
                                "description": "Wifi hotspot data usage in bytes.",
                                "example": 1229880709321352700,
                                "format": "int64",
                                "type": "integer"
                              }
                            },
                            "type": "object",
                            "x-readme-ref-name": "DataUsageResponseObjectResponseBody"
                          },
                          "model": {
                            "description": "The model of the gateway installed on the asset.  Valid values: `AG15`, `AG24`, `AG24EU`, `AG26`, `AG26EU`, `AG41`, `AG41EU`, `AG45`, `AG45EU`, `AG46`, `AG46EU`, `AG46P`, `AG46PEU`, `AG51`, `AG51EU`, `AG52`, `AG52EU`, `AG53`, `AG53EU`, `IG15`, `IG21`, `IG41`, `IG61`, `SG1`, `SG1B`, `SG1G`, `SG1G32`, `SG1x`, `VG32`, `VG33`, `VG34`, `VG34EU`, `VG34FN`, `VG34M`, `VG54ATT`, `VG54EU`, `VG54FN`, `VG54NA`, `VG54NAE`, `VG54NAH`, `VG55EU`, `VG55FN`, `VG55NA`",
                            "enum": [
                              "AG15",
                              "AG24",
                              "AG24EU",
                              "AG26",
                              "AG26EU",
                              "AG41",
                              "AG41EU",
                              "AG45",
                              "AG45EU",
                              "AG46",
                              "AG46EU",
                              "AG46P",
                              "AG46PEU",
                              "AG51",
                              "AG51EU",
                              "AG52",
                              "AG52EU",
                              "AG53",
                              "AG53EU",
                              "IG15",
                              "IG21",
                              "IG41",
                              "IG61",
                              "SG1",
                              "SG1B",
                              "SG1G",
                              "SG1G32",
                              "SG1x",
                              "VG32",
                              "VG33",
                              "VG34",
                              "VG34EU",
                              "VG34FN",
                              "VG34M",
                              "VG54ATT",
                              "VG54EU",
                              "VG54FN",
                              "VG54NA",
                              "VG54NAE",
                              "VG54NAH",
                              "VG55EU",
                              "VG55FN",
                              "VG55NA"
                            ],
                            "example": "VG34",
                            "type": "string"
                          },
                          "serial": {
                            "description": "The serial number of the gateway installed on the asset.",
                            "example": "GFRV-43N-VGX",
                            "type": "string"
                          }
                        },
                        "required": [
                          "model",
                          "serial"
                        ],
                        "type": "object",
                        "x-readme-ref-name": "GatewayResponseObjectResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysUnauthorizedErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysNotFoundErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysMethodNotAllowedErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysTooManyRequestsErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysInternalServerErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysNotImplementedErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysBadGatewayErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysServiceUnavailableErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysGatewayTimeoutErrorResponseBody"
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
                  "x-readme-ref-name": "GatewaysGetGatewaysBadRequestErrorResponseBody"
                }
              }
            },
            "description": "Bad Request response."
          }
        },
        "summary": "List all gateways",
        "tags": [
          "Gateways"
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
  "x-original-swagger-version": "2.0"
}
````
