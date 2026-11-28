.class final Lcom/sun/jersey/core/spi/factory/ResponseImpl$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/core/Response$StatusType;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/factory/ResponseImpl;->toStatusType(I)Ljavax/ws/rs/core/Response$StatusType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field final synthetic val$statusCode:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl$1;->val$statusCode:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getFamily()Ljavax/ws/rs/core/Response$Status$Family;
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl$1;->val$statusCode:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->toFamilyCode(I)Ljavax/ws/rs/core/Response$Status$Family;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getReasonPhrase()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatusCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl$1;->val$statusCode:I

    .line 2
    .line 3
    return v0
.end method
