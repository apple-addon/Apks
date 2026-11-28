.class public final Lcom/apple/android/music/common/views/u;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:LNj/l;


# direct methods
.method public constructor <init>(LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/u;->a:LNj/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEventMainThread(Lcom/apple/android/music/events/PlayerFragmentExpandedEvent;)V
    .locals 0

    .line 1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/views/u;->a:LNj/l;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
