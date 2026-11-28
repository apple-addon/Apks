.class Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->callback(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;->this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Integer;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;->this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    invoke-interface {v0, p1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;->this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    invoke-interface {p1}, Lja/k;->onComplete()V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;->accept(Ljava/lang/Integer;)V

    return-void
.end method
