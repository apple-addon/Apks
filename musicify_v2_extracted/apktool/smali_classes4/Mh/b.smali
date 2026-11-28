.class public final LMh/b;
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
.field public final a:LA6/h;


# direct methods
.method public constructor <init>(LA6/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/b;->a:LA6/h;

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
    iget-object p0, p0, LMh/b;->a:LA6/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LA6/h;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzh/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lzh/q;->b(Lzh/o;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 18
    .line 19
    invoke-interface {p1, v0}, Lzh/o;->a(LAh/b;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
