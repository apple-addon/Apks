.class public final LJh/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/h;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJh/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/h<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+TR;>;"
        }
    .end annotation
.end field

.field public c:LAh/b;


# direct methods
.method public constructor <init>(Lzh/h;LDh/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TR;>;",
            "LDh/g<",
            "-TT;+TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJh/g$a;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LJh/g$a;->b:LDh/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJh/g$a;->c:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LJh/g$a;->c:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LJh/g$a;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/h;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    iget-object p0, p0, LJh/g$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lzh/h;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, LJh/g$a;->c:LAh/b;

    .line 2
    .line 3
    sget-object v1, LEh/b;->DISPOSED:LEh/b;

    .line 4
    .line 5
    iput-object v1, p0, LJh/g$a;->c:LAh/b;

    .line 6
    .line 7
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJh/g$a;->c:LAh/b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJh/g$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lzh/h;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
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
    iget-object v0, p0, LJh/g$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, LJh/g$a;->b:LDh/g;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "The mapper returned a null item"

    .line 10
    .line 11
    invoke-static {p0, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, p0}, Lzh/h;->onSuccess(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, p0}, Lzh/h;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
