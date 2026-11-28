.class public final synthetic LJ4/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements Lzh/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/l0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iput-boolean p2, p0, LJ4/l0;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public e(LJ4/r;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/l0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    iget-boolean p0, p0, LJ4/l0;->a:Z

    .line 8
    .line 9
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->a0(LJ4/q;IZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public subscribe(Lzh/n;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/l0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/l0;->a:Z

    .line 6
    .line 7
    check-cast p1, LMh/a$a;

    .line 8
    .line 9
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->a(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;ZLMh/a$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
