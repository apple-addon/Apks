.class Lcom/auraudio/music/qr/QrManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll7/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/qr/QrManager;->decodeQrcode(Ljava/lang/String;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/qr/QrManager;

.field final synthetic val$imagePath:Ljava/lang/String;

.field final synthetic val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/qr/QrManager;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/qr/QrManager$1;->this$0:Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/qr/QrManager$1;->val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/qr/QrManager$1;->val$imagePath:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAnalyzeFailed()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager$1;->val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/qr/QrManager$1;->val$imagePath:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/Exception;

    .line 8
    .line 9
    const-string v3, "onAnalyzeFailed"

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;->onDecodeFailed(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onAnalyzeSuccess(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/qr/QrManager$1;->val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager$1;->val$imagePath:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {p1, v0, p2}, Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;->onDecoded(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
