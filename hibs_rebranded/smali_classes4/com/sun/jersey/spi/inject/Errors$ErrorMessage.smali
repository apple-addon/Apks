.class public Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/inject/Errors;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ErrorMessage"
.end annotation


# instance fields
.field final isFatal:Z

.field final message:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->message:Ljava/lang/String;

    .line 4
    iput-boolean p2, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->isFatal:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ZLcom/sun/jersey/spi/inject/Errors$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    check-cast p1, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->message:Ljava/lang/String;

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p1, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->message:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v1, :cond_3

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    iget-object v2, p1, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->message:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_3

    .line 34
    .line 35
    :goto_0
    return v0

    .line 36
    :cond_3
    iget-boolean v1, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->isFatal:Z

    .line 37
    .line 38
    iget-boolean p1, p1, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->isFatal:Z

    .line 39
    .line 40
    if-eq v1, p1, :cond_4

    .line 41
    .line 42
    return v0

    .line 43
    :cond_4
    const/4 p1, 0x1

    .line 44
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->message:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const/16 v1, 0x6f

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    mul-int/lit8 v1, v1, 0x25

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;->isFatal:Z

    .line 17
    .line 18
    add-int/2addr v1, v0

    .line 19
    return v1
.end method
