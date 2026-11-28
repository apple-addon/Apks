.class public final Lh9/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lh9/d$a;

.field public final synthetic b:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lh9/d$a;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh9/e;->a:Lh9/d$a;

    .line 5
    .line 6
    iput-object p2, p0, Lh9/e;->b:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lh9/e;->a:Lh9/d$a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v1, p0}, Lh9/d$a;->accept(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/apple/android/music/common/r;->h0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    new-array v0, v0, [Landroid/util/Pair;

    .line 28
    .line 29
    iget-object p0, p0, Lh9/e;->b:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 30
    .line 31
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/player/L0;->u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v1, p0}, Lh9/d$a;->accept(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
