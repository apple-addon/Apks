.class Lcom/auraudio/music/online/df/DingFangApi$36;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/online/df/DingFangApi;->requestBuyAlbumOrSingleAudio(JJJLjava/lang/String;Lcom/auraudio/music/online/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$callback:Lcom/auraudio/music/online/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DingFangApi$36;->val$callback:Lcom/auraudio/music/online/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onErrorResponse(LG2/t;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/df/DingFangApi;->access$200()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "error : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/online/df/DingFangApi$36;->val$callback:Lcom/auraudio/music/online/e;

    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/online/g;

    .line 32
    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/online/g;-><init>(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const/16 p1, -0x64

    .line 37
    .line 38
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/online/e;->onResult(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
