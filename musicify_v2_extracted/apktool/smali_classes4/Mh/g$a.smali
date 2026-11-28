.class public final LMh/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMh/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/o<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LMh/g;


# direct methods
.method public constructor <init>(LMh/g;Lzh/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/g$a;->b:LMh/g;

    .line 5
    .line 6
    iput-object p2, p0, LMh/g$a;->a:Lzh/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LMh/g$a;->a:Lzh/o;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lzh/o;->a(LAh/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LMh/g$a;->b:LMh/g;

    .line 2
    .line 3
    iget-object v0, v0, LMh/g;->b:LG6/j;

    .line 4
    .line 5
    invoke-virtual {v0}, LG6/j;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    invoke-static {v0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LBh/a;

    .line 14
    .line 15
    filled-new-array {p1, v0}, [Ljava/lang/Throwable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p1}, LBh/a;-><init>([Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    move-object p1, v1

    .line 23
    :goto_0
    iget-object p0, p0, LMh/g$a;->a:Lzh/o;

    .line 24
    .line 25
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LMh/g$a;->a:Lzh/o;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, LMh/g$a;->b:LMh/g;

    .line 4
    .line 5
    iget-object p0, p0, LMh/g;->b:LG6/j;

    .line 6
    .line 7
    invoke-virtual {p0}, LG6/j;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, p1}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
