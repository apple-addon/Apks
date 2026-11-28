.class Lcom/auraudio/music/qr/QrManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/xqrcode/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/qr/QrManager;->setOnDecodeCallback(Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/qr/QrManager;

.field final synthetic val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/qr/QrManager;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/qr/QrManager$2;->this$0:Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/qr/QrManager$2;->val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDecodeFailed(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager$2;->val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;->onDecodeFailed(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onDecoded(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/QrManager$2;->val$onDecodeCallback:Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;->onDecoded(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
