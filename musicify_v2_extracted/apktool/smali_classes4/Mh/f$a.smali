.class public final LMh/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMh/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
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

.field public final b:LG6/i;

.field public c:Z


# direct methods
.method public constructor <init>(Lzh/o;LG6/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/f$a;->a:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, LMh/f$a;->b:LG6/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, LMh/f$a;->a:Lzh/o;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LMh/f$a;->b:LG6/i;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LG6/i;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p1}, Lzh/o;->a(LAh/b;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    invoke-static {v1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    iput-boolean v2, p0, LMh/f$a;->c:Z

    .line 18
    .line 19
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 20
    .line 21
    .line 22
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 23
    .line 24
    invoke-interface {v0, p0}, Lzh/o;->a(LAh/b;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LMh/f$a;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p0, p0, LMh/f$a;->a:Lzh/o;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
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
    iget-boolean v0, p0, LMh/f$a;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, LMh/f$a;->a:Lzh/o;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
