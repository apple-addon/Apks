.class public final LMh/o;
.super Lzh/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMh/o$a;
    }
.end annotation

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
.field public final a:Lzh/m;

.field public final b:Lzh/l;


# direct methods
.method public constructor <init>(Lzh/m;Lzh/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/o;->a:Lzh/m;

    .line 5
    .line 6
    iput-object p2, p0, LMh/o;->b:Lzh/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k(Lzh/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LMh/o$a;

    .line 2
    .line 3
    iget-object v1, p0, LMh/o;->a:Lzh/m;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LMh/o$a;-><init>(Lzh/o;Lzh/m;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lzh/o;->a(LAh/b;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LMh/o;->b:Lzh/l;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lzh/l;->c(Ljava/lang/Runnable;)LAh/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    iget-object p1, v0, LMh/o$a;->b:LEh/e;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {p1, p0}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method
