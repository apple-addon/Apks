.class public final Lcom/sun/jersey/localization/LocalizableMessage;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/localization/Localizable;


# instance fields
.field private final _args:[Ljava/lang/Object;

.field private final _bundlename:Ljava/lang/String;

.field private final _key:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/localization/LocalizableMessage;->_bundlename:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/localization/LocalizableMessage;->_key:Ljava/lang/String;

    .line 7
    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    new-array p3, p1, [Ljava/lang/Object;

    .line 12
    .line 13
    :cond_0
    iput-object p3, p0, Lcom/sun/jersey/localization/LocalizableMessage;->_args:[Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public getArguments()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/localization/LocalizableMessage;->_args:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/localization/LocalizableMessage;->_key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResourceBundleName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/localization/LocalizableMessage;->_bundlename:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
