.class public final Lcom/sun/jersey/impl/SpiMessages;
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
    const-string v1, "com.sun.jersey.impl.spi"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 9
    .line 10
    new-instance v0, Lcom/sun/jersey/localization/Localizer;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/sun/jersey/localization/Localizer;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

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

.method public static DEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/SpiMessages;->localizableDEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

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

.method public static DEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/SpiMessages;->localizableDEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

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
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/SpiMessages;->localizableILLEGAL_CONFIG_SYNTAX()Lcom/sun/jersey/localization/Localizable;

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

.method public static ILLEGAL_PROVIDER_CLASS_NAME(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/sun/jersey/impl/SpiMessages;->localizableILLEGAL_PROVIDER_CLASS_NAME(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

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

.method public static PROVIDER_CLASS_COULD_NOT_BE_LOADED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/SpiMessages;->localizablePROVIDER_CLASS_COULD_NOT_BE_LOADED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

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

.method public static PROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/impl/SpiMessages;->localizablePROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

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

.method public static PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/sun/jersey/impl/SpiMessages;->localizablePROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;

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

.method public static TEMPLATE_NAME_TO_VALUE_NOT_NULL()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/SpiMessages;->localizableTEMPLATE_NAME_TO_VALUE_NOT_NULL()Lcom/sun/jersey/localization/Localizable;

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

.method public static URITEMPLATE_CANNOT_BE_NULL()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

    .line 2
    .line 3
    invoke-static {}, Lcom/sun/jersey/impl/SpiMessages;->localizableURITEMPLATE_CANNOT_BE_NULL()Lcom/sun/jersey/localization/Localizable;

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

.method public static localizableDEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "dependent.class.of.provider.format.error"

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

.method public static localizableDEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "dependent.class.of.provider.not.found"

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

.method public static localizableILLEGAL_CONFIG_SYNTAX()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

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

.method public static localizableILLEGAL_PROVIDER_CLASS_NAME(Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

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

.method public static localizablePROVIDER_CLASS_COULD_NOT_BE_LOADED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "provider.class.could.not.be.loaded"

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

.method public static localizablePROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "provider.could.not.be.created"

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

.method public static localizablePROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const-string v1, "provider.not.found"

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

.method public static localizableTEMPLATE_NAME_TO_VALUE_NOT_NULL()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "template.name.to.value.not.null"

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

.method public static localizableURITEMPLATE_CANNOT_BE_NULL()Lcom/sun/jersey/localization/Localizable;
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/impl/SpiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "uritemplate.cannot.be.null"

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
