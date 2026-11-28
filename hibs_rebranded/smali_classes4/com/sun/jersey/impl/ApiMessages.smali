.class public final Lcom/sun/jersey/impl/ApiMessages;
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
    const-string v1, "com.sun.jersey.impl.api"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/sun/jersey/localization/LocalizableMessageFactory;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/sun/jersey/impl/ApiMessages;->messageFactory:Lcom/sun/jersey/localization/LocalizableMessageFactory;

    .line 9
    .line 10
    new-instance v0, Lcom/sun/jersey/localization/Localizer;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/sun/jersey/localization/Localizer;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/sun/jersey/impl/ApiMessages;->localizer:Lcom/sun/jersey/localization/Localizer;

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
