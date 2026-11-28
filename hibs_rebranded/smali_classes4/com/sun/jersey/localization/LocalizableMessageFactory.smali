.class public Lcom/sun/jersey/localization/LocalizableMessageFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final _bundlename:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/localization/LocalizableMessageFactory;->_bundlename:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public varargs getMessage(Ljava/lang/String;[Ljava/lang/Object;)Lcom/sun/jersey/localization/Localizable;
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/localization/LocalizableMessage;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/localization/LocalizableMessageFactory;->_bundlename:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2}, Lcom/sun/jersey/localization/LocalizableMessage;-><init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
