.class public final Lcom/sun/jersey/impl/ImplMessages;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final localizer:Lcom/sun/jersey/localization/Localizer;

.field private static final messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "com.sun.jersey.impl.impl"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 9
    .line 10
    new-instance v0, Lcom/sun/jersey/localization/Localizer;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/sun/jersey/localization/Localizer;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static AMBIGUOUS_CTORS(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_CTORS(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_PARAMETER(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_PARAMETER(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_RMS_IN(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static/range {p0 .. p6}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_RMS_IN(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_RMS_OUT(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static/range {p0 .. p6}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_RMS_OUT(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_RR_PATH(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_RR_PATH(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_SRLS(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_SRLS(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_SRMS_IN(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static/range {p0 .. p7}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_SRMS_IN(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static AMBIGUOUS_SRMS_OUT(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static/range {p0 .. p7}, Lcom/sun/jersey/impl/ImplMessages;->localizableAMBIGUOUS_SRMS_OUT(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_ACCEPT_FIELD(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_ACCEPT_FIELD(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_CLASS_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_CLASS_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_CLASS_PRODUCEMIME(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_CLASS_PRODUCEMIME(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_CONTENT_TYPE(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_CONTENT_TYPE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_METHOD_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_METHOD_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_METHOD_HTTPMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_METHOD_HTTPMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_METHOD_PRODUCEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_METHOD_PRODUCEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_MIME_TYPE(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_MIME_TYPE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BAD_URITEMPLATE(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableBAD_URITEMPLATE(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static BYTE_ARRAY_CANNOT_BE_NULL()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableBYTE_ARRAY_CANNOT_BE_NULL()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static DEFAULT_COULD_NOT_PROCESS_CONSTRUCTOR(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableDEFAULT_COULD_NOT_PROCESS_CONSTRUCTOR(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static DEFAULT_COULD_NOT_PROCESS_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableDEFAULT_COULD_NOT_PROCESS_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_GET_CONSUMES_ENTITY(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_GET_CONSUMES_ENTITY(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_GET_CONSUMES_FORM_PARAM(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_GET_CONSUMES_FORM_PARAM(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_GET_RETURNS_VOID(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_GET_RETURNS_VOID(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_MARSHALLING_JAXB(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_MARSHALLING_JAXB(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_NO_SUB_RES_METHOD_LOCATOR_FOUND(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_NO_SUB_RES_METHOD_LOCATOR_FOUND(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_PROCESSING_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_PROCESSING_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_RES_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_RES_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_RES_URI_PATH_REQUIRED(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_RES_URI_PATH_REQUIRED(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_SUBRES_LOC_HAS_ENTITY_PARAM(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_SUBRES_LOC_HAS_ENTITY_PARAM(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_SUBRES_LOC_RETURNS_VOID(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_SUBRES_LOC_RETURNS_VOID(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_SUBRES_LOC_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_SUBRES_LOC_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_SUBRES_METHOD_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_SUBRES_METHOD_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ERROR_UNMARSHALLING_JAXB(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableERROR_UNMARSHALLING_JAXB(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static EXCEPTION_INVOKING_RESOURCE_METHOD()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableEXCEPTION_INVOKING_RESOURCE_METHOD()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static FAILED_TO_CREATE_WEB_RESOURCE(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableFAILED_TO_CREATE_WEB_RESOURCE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static FATAL_ISSUES_FOUND_AT_RES_CLASS(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableFATAL_ISSUES_FOUND_AT_RES_CLASS(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static GENERIC_TYPE_NOT_SUPPORTED(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableGENERIC_TYPE_NOT_SUPPORTED(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ILLEGAL_CONFIG_SYNTAX()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableILLEGAL_CONFIG_SYNTAX()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static ILLEGAL_INITIAL_CAPACITY(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableILLEGAL_INITIAL_CAPACITY(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ILLEGAL_LOAD_FACTOR(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableILLEGAL_LOAD_FACTOR(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ILLEGAL_PROVIDER_CLASS_NAME(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableILLEGAL_PROVIDER_CLASS_NAME(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static MULTIPLE_HTTP_METHOD_DESIGNATORS(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableMULTIPLE_HTTP_METHOD_DESIGNATORS(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NESTED_ERROR(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableNESTED_ERROR(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NEW_AR_CREATED_BY_INTROSPECTION_MODELER(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableNEW_AR_CREATED_BY_INTROSPECTION_MODELER(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NON_PUB_RES_METHOD(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableNON_PUB_RES_METHOD(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NON_PUB_SUB_RES_LOC(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableNON_PUB_SUB_RES_LOC(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NON_PUB_SUB_RES_METHOD(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableNON_PUB_SUB_RES_METHOD(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NOT_VALID_DYNAMICRESOLVINGMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableNOT_VALID_DYNAMICRESOLVINGMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NOT_VALID_HTTPMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableNOT_VALID_HTTPMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static NO_ROOT_RES_IN_RES_CFG()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableNO_ROOT_RES_IN_RES_CFG()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static NO_WEBRESOURCECLASS_IN_WEBXML()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableNO_WEBRESOURCECLASS_IN_WEBXML()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static OBJECT_NOT_A_WEB_RESOURCE(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableOBJECT_NOT_A_WEB_RESOURCE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static PROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizablePROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static PROVIDER_NOT_FOUND(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizablePROVIDER_NOT_FOUND(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static QUALITY_GREATER_THAN_ONE(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableQUALITY_GREATER_THAN_ONE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static QUALITY_MORE_THAN_THREE(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableQUALITY_MORE_THAN_THREE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static RESOURCE_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableRESOURCE_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static RESOURCE_MIMETYPE_NOT_IN_PRODUCE_MIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/ImplMessages;->localizableRESOURCE_MIMETYPE_NOT_IN_PRODUCE_MIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static RESOURCE_NOT_ACCEPTABLE(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableRESOURCE_NOT_ACCEPTABLE(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static ROOT_RES_NO_PUBLIC_CTOR(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/ImplMessages;->localizableROOT_RES_NO_PUBLIC_CTOR(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static SUB_RES_METHOD_TREATED_AS_RES_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/ImplMessages;->localizableSUB_RES_METHOD_TREATED_AS_RES_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static UNABLE_TO_WRITE_MIMEMULTIPART()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableUNABLE_TO_WRITE_MIMEMULTIPART()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static WEB_APP_ALREADY_INITIATED()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/ImplMessages;->localizableWEB_APP_ALREADY_INITIATED()Lcom/sun/jersey/localization/Localizable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/sun/jersey/localization/Localizer;->localize(Lcom/sun/jersey/localization/Localizable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static localizableAMBIGUOUS_CTORS(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.ctors"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableAMBIGUOUS_PARAMETER(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.parameter"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableAMBIGUOUS_RMS_IN(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.rms.in"

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    const/4 p0, 0x3

    .line 18
    aput-object p3, v2, p0

    .line 19
    .line 20
    const/4 p0, 0x4

    .line 21
    aput-object p4, v2, p0

    .line 22
    .line 23
    const/4 p0, 0x5

    .line 24
    aput-object p5, v2, p0

    .line 25
    .line 26
    const/4 p0, 0x6

    .line 27
    aput-object p6, v2, p0

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static localizableAMBIGUOUS_RMS_OUT(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.rms.out"

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    const/4 p0, 0x3

    .line 18
    aput-object p3, v2, p0

    .line 19
    .line 20
    const/4 p0, 0x4

    .line 21
    aput-object p4, v2, p0

    .line 22
    .line 23
    const/4 p0, 0x5

    .line 24
    aput-object p5, v2, p0

    .line 25
    .line 26
    const/4 p0, 0x6

    .line 27
    aput-object p6, v2, p0

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static localizableAMBIGUOUS_RR_PATH(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.rr.path"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableAMBIGUOUS_SRLS(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.srls"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableAMBIGUOUS_SRMS_IN(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.srms.in"

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    new-array v2, v2, [Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    aput-object p0, v2, v3

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    aput-object p1, v2, p0

    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    aput-object p2, v2, p0

    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    aput-object p3, v2, p0

    .line 20
    .line 21
    const/4 p0, 0x4

    .line 22
    aput-object p4, v2, p0

    .line 23
    .line 24
    const/4 p0, 0x5

    .line 25
    aput-object p5, v2, p0

    .line 26
    .line 27
    const/4 p0, 0x6

    .line 28
    aput-object p6, v2, p0

    .line 29
    .line 30
    const/4 p0, 0x7

    .line 31
    aput-object p7, v2, p0

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static localizableAMBIGUOUS_SRMS_OUT(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "ambiguous.srms.out"

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    new-array v2, v2, [Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    aput-object p0, v2, v3

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    aput-object p1, v2, p0

    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    aput-object p2, v2, p0

    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    aput-object p3, v2, p0

    .line 20
    .line 21
    const/4 p0, 0x4

    .line 22
    aput-object p4, v2, p0

    .line 23
    .line 24
    const/4 p0, 0x5

    .line 25
    aput-object p5, v2, p0

    .line 26
    .line 27
    const/4 p0, 0x6

    .line 28
    aput-object p6, v2, p0

    .line 29
    .line 30
    const/4 p0, 0x7

    .line 31
    aput-object p7, v2, p0

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static localizableBAD_ACCEPT_FIELD(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.accept.field"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableBAD_CLASS_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.class.consumemime"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableBAD_CLASS_PRODUCEMIME(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.class.producemime"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableBAD_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.consumemime"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableBAD_CONTENT_TYPE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.content.type"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableBAD_METHOD_CONSUMEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.method.consumemime"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableBAD_METHOD_HTTPMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.method.httpmethod"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableBAD_METHOD_PRODUCEMIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.method.producemime"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableBAD_MIME_TYPE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.mime.type"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableBAD_URITEMPLATE(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "bad.uritemplate"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableBYTE_ARRAY_CANNOT_BE_NULL()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "byte.array.cannot.be.null"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static localizableDEFAULT_COULD_NOT_PROCESS_CONSTRUCTOR(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "default.could.not.process.constructor"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableDEFAULT_COULD_NOT_PROCESS_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "default.could.not.process.method"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableERROR_GET_CONSUMES_ENTITY(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.get.consumes.entity"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_GET_CONSUMES_FORM_PARAM(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.get.consumes.form.param"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_GET_RETURNS_VOID(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.get.returns.void"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_MARSHALLING_JAXB(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.marshalling.jaxb"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_NO_SUB_RES_METHOD_LOCATOR_FOUND(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.no.sub.res.method.locator.found"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_PROCESSING_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.processing.method"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableERROR_RES_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.res.uri.path.invalid"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableERROR_RES_URI_PATH_REQUIRED(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.res.uri.path.required"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_SUBRES_LOC_HAS_ENTITY_PARAM(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.subres.loc.has.entity.param"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_SUBRES_LOC_RETURNS_VOID(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.subres.loc.returns.void"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableERROR_SUBRES_LOC_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.subres.loc.uri.path.invalid"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableERROR_SUBRES_METHOD_URI_PATH_INVALID(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.subres.method.uri.path.invalid"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableERROR_UNMARSHALLING_JAXB(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "error.unmarshalling.jaxb"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableEXCEPTION_INVOKING_RESOURCE_METHOD()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "exception.invoking.resource.method"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static localizableFAILED_TO_CREATE_WEB_RESOURCE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "failed.to.create.web.resource"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableFATAL_ISSUES_FOUND_AT_RES_CLASS(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "fatal.issues.found.at.res.class"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableGENERIC_TYPE_NOT_SUPPORTED(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "generic.type.not.supported"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableILLEGAL_CONFIG_SYNTAX()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "illegal.config.syntax"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static localizableILLEGAL_INITIAL_CAPACITY(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "illegal.initial.capacity"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableILLEGAL_LOAD_FACTOR(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "illegal.load.factor"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableILLEGAL_PROVIDER_CLASS_NAME(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "illegal.provider.class.name"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableMULTIPLE_HTTP_METHOD_DESIGNATORS(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "multiple.http.method.designators"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableNESTED_ERROR(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "nested.error"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableNEW_AR_CREATED_BY_INTROSPECTION_MODELER(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "new.ar.created.by.introspection.modeler"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableNON_PUB_RES_METHOD(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "non.pub.res.method"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableNON_PUB_SUB_RES_LOC(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "non.pub.sub.res.loc"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableNON_PUB_SUB_RES_METHOD(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "non.pub.sub.res.method"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableNOT_VALID_DYNAMICRESOLVINGMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "not.valid.dynamicresolvingmethod"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableNOT_VALID_HTTPMETHOD(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "not.valid.httpmethod"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableNO_ROOT_RES_IN_RES_CFG()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "no.root.res.in.res.cfg"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static localizableNO_WEBRESOURCECLASS_IN_WEBXML()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "no.webresourceclass.in.webxml"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static localizableOBJECT_NOT_A_WEB_RESOURCE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "object.not.a.webResource"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizablePROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "provider.could.not.be.created"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizablePROVIDER_NOT_FOUND(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "provider.not.found"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableQUALITY_GREATER_THAN_ONE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "quality.greater.than.one"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableQUALITY_MORE_THAN_THREE(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "quality.more.than.three"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableRESOURCE_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "resource.method"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableRESOURCE_MIMETYPE_NOT_IN_PRODUCE_MIME(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "resource.mimetype.not.in.produceMime"

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    aput-object p2, v2, p0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static localizableRESOURCE_NOT_ACCEPTABLE(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "resource.not.acceptable"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableROOT_RES_NO_PUBLIC_CTOR(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "root.res.no.public.ctor"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static localizableSUB_RES_METHOD_TREATED_AS_RES_METHOD(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "sub.res.method.treated.as.res.method"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object p0, v2, v3

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    aput-object p1, v2, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static localizableUNABLE_TO_WRITE_MIMEMULTIPART()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "unable.to.write.mimemultipart"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static localizableWEB_APP_ALREADY_INITIATED()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/ImplMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "web.app.already.initiated"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;->getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method
