.class public final LKh/b;
.super Lzh/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/common/activity/PlayerActivity$e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/b;->a:Lcom/apple/android/music/common/activity/PlayerActivity$e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LKh/b$a;-><init>(Lzh/k;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object p0, p0, LKh/b;->a:Lcom/apple/android/music/common/activity/PlayerActivity$e;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$e;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->a1:LKh/b$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p0}, LKh/b$a;->a(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
