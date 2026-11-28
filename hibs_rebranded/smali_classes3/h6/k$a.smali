.class public Lh6/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh6/k;->A1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lh6/k;


# direct methods
.method public constructor <init>(Lh6/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/k$a;->a:Lh6/k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getCacheDownloadList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lk6/a;

    .line 14
    .line 15
    sget v2, Lk6/a;->c:I

    .line 16
    .line 17
    invoke-direct {v1, p1, v2}, Lk6/a;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
