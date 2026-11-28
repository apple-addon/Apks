.class public final LMh/h;
.super Lzh/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/m<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LFh/a$i;


# direct methods
.method public constructor <init>(LFh/a$i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/h;->a:LFh/a$i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Lzh/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p0, p0, LMh/h;->a:LFh/a$i;

    .line 2
    .line 3
    iget-object p0, p0, LFh/a$i;->a:Ljava/lang/Throwable;

    .line 4
    .line 5
    sget-object v0, LRh/f;->a:LRh/f$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lzh/o;->a(LAh/b;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
