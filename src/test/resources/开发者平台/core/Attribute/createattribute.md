# Create an attribute

Creates a new attribute in the organization.

**Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href="https://forms.gle/zkD4NCH7HjKb7mm69" target="_blank">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href="https://www.samsara.com/help" target="_blank">submit a case</a> to our support team.

To use this endpoint, select **Write Attributes** under the Setup & Administration category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>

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
    "/attributes": {
      "post": {
        "description": "Creates a new attribute in the organization. \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.\n\nTo use this endpoint, select **Write Attributes** under the Setup & Administration category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>",
        "operationId": "createAttribute",
        "requestBody": {
          "content": {
            "application/json": {
              "schema": {
                "description": "A request body to create an Attribute.",
                "properties": {
                  "attributeType": {
                    "default": "multi-select",
                    "description": "Denotes the data type of the attribute's values. Valid values: `single-select`, `multi-select`, `text`, `freeform-multi-select`, `number`, `date`.",
                    "enum": [
                      "single-select",
                      "multi-select",
                      "text",
                      "freeform-multi-select",
                      "number",
                      "date"
                    ],
                    "example": "single-select",
                    "type": "string"
                  },
                  "entities": {
                    "description": "Entities that will be applied to this attribute",
                    "items": {
                      "properties": {
                        "dateValues": {
                          "description": "Date values that can be associated with this attribute in RFC 3339 full-date format (YYYY-MM-DD)",
                          "items": {
                            "format": "date",
                            "type": "string"
                          },
                          "type": "array"
                        },
                        "entityId": {
                          "description": "Entity id, based on the entity type.",
                          "type": "string"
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
                        "numberValues": {
                          "description": "Number values that can be associated with this attribute",
                          "items": {
                            "format": "double",
                            "type": "number"
                          },
                          "type": "array"
                        },
                        "stringValues": {
                          "description": "String values that can be associated with this attribute",
                          "items": {
                            "type": "string"
                          },
                          "type": "array"
                        }
                      },
                      "type": "object",
                      "x-readme-ref-name": "CreateAttributeRequest_entities"
                    },
                    "type": "array"
                  },
                  "entityType": {
                    "description": "Denotes the type of entity, driver or asset.",
                    "enum": [
                      "driver",
                      "asset"
                    ],
                    "example": "asset",
                    "type": "string"
                  },
                  "name": {
                    "description": "Name",
                    "example": "License Certifications",
                    "type": "string"
                  },
                  "numberValues": {
                    "description": "Number values that can be associated with this attribute",
                    "items": {
                      "format": "double",
                      "type": "number"
                    },
                    "type": "array"
                  },
                  "stringValues": {
                    "description": "String values that can be associated with this attribute",
                    "items": {
                      "type": "string"
                    },
                    "type": "array"
                  },
                  "unit": {
                    "default": "NO_UNIT",
                    "description": "Unit of the attribute (only for Number attributes).",
                    "enum": [
                      "NO_UNIT",
                      "METER",
                      "POUND",
                      "TON",
                      "KILOGRAM",
                      "INCH",
                      "FOOT",
                      "GALLON",
                      "LITER",
                      "BARREL",
                      "POUND_PER_SQUARE_INCH",
                      "BAR",
                      "KILOPASCAL",
                      "FAHRENHEIT",
                      "CELSIUS",
                      "USD",
                      "CAD",
                      "EUR",
                      "GBP",
                      "MXN",
                      "HOUR",
                      "MINUTE",
                      "DAY",
                      "MILE_PER_HOUR",
                      "KILOMETER_PER_HOUR",
                      "HORSEPOWER",
                      "KILOWATT",
                      "BTU_PER_HOUR",
                      "KILOWATT_HOUR",
                      "BTU",
                      "HERTZ",
                      "REVOLUTION_PER_MINUTE",
                      "DECIBEL"
                    ],
                    "example": "METER",
                    "type": "string"
                  }
                },
                "required": [
                  "attributeType",
                  "entityType",
                  "name"
                ],
                "type": "object",
                "x-readme-ref-name": "CreateAttributeRequest"
              }
            }
          },
          "description": "The attribute to create.",
          "required": true
        },
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "properties": {
                    "data": {
                      "allOf": [
                        {
                          "properties": {
                            "attributeType": {
                              "default": "multi-select",
                              "description": "Denotes the data type of the attribute's values. Valid values: `single-select`, `multi-select`, `text`, `freeform-multi-select`, `number`, `date`.",
                              "enum": [
                                "single-select",
                                "multi-select",
                                "text",
                                "freeform-multi-select",
                                "number",
                                "date"
                              ],
                              "example": "single-select",
                              "type": "string"
                            },
                            "entityType": {
                              "description": "Denotes the type of entity, driver or asset. Valid values: `driver`, `asset`.",
                              "enum": [
                                "driver",
                                "asset"
                              ],
                              "example": "asset",
                              "type": "string"
                            },
                            "id": {
                              "description": "The samsara id of the attribute object.",
                              "example": "123e4567-e89b-12d3-a456-426614174000",
                              "type": "string"
                            },
                            "name": {
                              "description": "Name of attribute.",
                              "example": "License Certifications",
                              "type": "string"
                            },
                            "numberValues": {
                              "description": "Number values that can be associated with this attribute. Note: this field is `null` for `text` and `freeform-multi-select` attribute types.`",
                              "items": {
                                "format": "double",
                                "type": "number"
                              },
                              "type": "array"
                            },
                            "stringValues": {
                              "description": "String values that can be associated with this attribute. Note: this field is `null` for `text` and `freeform-multi-select` attribute types.`",
                              "items": {
                                "type": "string"
                              },
                              "type": "array"
                            },
                            "unit": {
                              "default": "NO_UNIT",
                              "description": "Unit of the attribute (only for Number attributes).",
                              "enum": [
                                "NO_UNIT",
                                "METER",
                                "POUND",
                                "TON",
                                "KILOGRAM",
                                "INCH",
                                "FOOT",
                                "GALLON",
                                "LITER",
                                "BARREL",
                                "POUND_PER_SQUARE_INCH",
                                "BAR",
                                "KILOPASCAL",
                                "FAHRENHEIT",
                                "CELSIUS",
                                "USD",
                                "CAD",
                                "EUR",
                                "GBP",
                                "MXN",
                                "HOUR",
                                "MINUTE",
                                "DAY",
                                "MILE_PER_HOUR",
                                "KILOMETER_PER_HOUR",
                                "HORSEPOWER",
                                "KILOWATT",
                                "BTU_PER_HOUR",
                                "KILOWATT_HOUR",
                                "BTU",
                                "HERTZ",
                                "REVOLUTION_PER_MINUTE",
                                "DECIBEL"
                              ],
                              "example": "METER",
                              "type": "string"
                            },
                            "values": {
                              "description": "Representation of values that includes ids. Note: this field is `null` for `text` and `freeform-multi-select` attribute types.`",
                              "items": {
                                "description": "A minified attribute value",
                                "properties": {
                                  "id": {
                                    "description": "The samsara id of this value object.",
                                    "example": "123e4567-e89b-12d3-a456-426614174000",
                                    "type": "string"
                                  },
                                  "stringValue": {
                                    "description": "The human-readable string for this value.",
                                    "example": "CDL",
                                    "type": "string"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "attributeValueTiny"
                              },
                              "type": "array"
                            }
                          },
                          "type": "object",
                          "x-readme-ref-name": "Attribute"
                        },
                        {
                          "properties": {
                            "entities": {
                              "description": "Entities that this attribute is applied onto",
                              "items": {
                                "properties": {
                                  "dateValues": {
                                    "description": "Date values that are associated with this attribute (RFC 3339 date format: YYYY-MM-DD).",
                                    "items": {
                                      "type": "string"
                                    },
                                    "type": "array"
                                  },
                                  "entityId": {
                                    "format": "int64",
                                    "type": "integer"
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
                                  "name": {
                                    "type": "string"
                                  },
                                  "numberValues": {
                                    "description": "Number values that are associated with this attribute. Note: this field is `null` for `text` and `freeform-multi-select` attribute types.`",
                                    "items": {
                                      "format": "double",
                                      "type": "number"
                                    },
                                    "type": "array"
                                  },
                                  "stringValues": {
                                    "description": "String values that are associated with this attribute. Note: this field is `null` for `text` and `freeform-multi-select` attribute types.`",
                                    "items": {
                                      "type": "string"
                                    },
                                    "type": "array"
                                  },
                                  "values": {
                                    "description": "Representation of values that includes ids. Note: this field is `null` for `text` and `freeform-multi-select` attribute types.`",
                                    "items": {
                                      "description": "A minified attribute value",
                                      "properties": {
                                        "id": {
                                          "description": "The samsara id of this value object.",
                                          "example": "123e4567-e89b-12d3-a456-426614174000",
                                          "type": "string"
                                        },
                                        "stringValue": {
                                          "description": "The human-readable string for this value.",
                                          "example": "CDL",
                                          "type": "string"
                                        }
                                      },
                                      "type": "object",
                                      "x-readme-ref-name": "attributeValueTiny"
                                    },
                                    "type": "array"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "AttributeEntity"
                              },
                              "type": "array"
                            }
                          },
                          "required": [
                            "entities"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "AttributeExpanded_allOf"
                        }
                      ],
                      "x-readme-ref-name": "AttributeExpanded"
                    }
                  },
                  "type": "object",
                  "x-readme-ref-name": "AttributeExpandedResponse"
                }
              }
            },
            "description": "Newly created attribute object with ID."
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
        "summary": "Create an attribute",
        "tags": [
          "Attributes"
        ],
        "x-codegen-request-body-name": "attribute"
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
      "name": "Attributes"
    }
  ],
  "x-original-swagger-version": "2.0"
}
````
