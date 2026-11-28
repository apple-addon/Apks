.class public final LKh/f;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LKh/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:LFh/a$e;

.field public final c:Lcom/apple/android/music/common/views/n0;


# direct methods
.method public constructor <init>(LKh/o;Lcom/apple/android/music/common/views/n0;)V
    .locals 1

    .line 1
    sget-object v0, LFh/a;->d:LFh/a$e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LKh/f;->b:LFh/a$e;

    .line 7
    .line 8
    iput-object p2, p0, LKh/f;->c:Lcom/apple/android/music/common/views/n0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LHh/h;

    .line 2
    .line 3
    iget-object v1, p0, LKh/f;->b:LFh/a$e;

    .line 4
    .line 5
    iget-object v2, p0, LKh/f;->c:Lcom/apple/android/music/common/views/n0;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, LHh/h;-><init>(Lzh/k;LFh/a$e;Lcom/apple/android/music/common/views/n0;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LKh/a;->a:Lzh/j;

    .line 11
    .line 12
    invoke-interface {p0, v0}, Lzh/j;->d(Lzh/k;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
