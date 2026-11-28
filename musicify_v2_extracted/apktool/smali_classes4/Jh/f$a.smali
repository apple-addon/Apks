.class public final LJh/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/o;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJh/f;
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
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:LAh/b;


# direct methods
.method public constructor <init>(Lzh/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJh/f$a;->a:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJh/f$a;->b:LAh/b;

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
    iput-object p1, p0, LJh/f$a;->b:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LJh/f$a;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/h;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LJh/f$a;->b:LAh/b;

    .line 2
    .line 3
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 7
    .line 8
    iput-object v0, p0, LJh/f$a;->b:LAh/b;

    .line 9
    .line 10
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJh/f$a;->b:LAh/b;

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
    .locals 1

    .line 1
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 2
    .line 3
    iput-object v0, p0, LJh/f$a;->b:LAh/b;

    .line 4
    .line 5
    iget-object p0, p0, LJh/f$a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lzh/h;->onError(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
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
    sget-object v0, LEh/b;->DISPOSED:LEh/b;

    .line 2
    .line 3
    iput-object v0, p0, LJh/f$a;->b:LAh/b;

    .line 4
    .line 5
    iget-object p0, p0, LJh/f$a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lzh/h;->onSuccess(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
