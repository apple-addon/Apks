.class public final LKh/n;
.super Lzh/i;
.source "MusicApp"

# interfaces
.implements LTh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/i<",
        "TT;>;",
        "LTh/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lzh/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/n;->a:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LKh/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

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
    new-instance v0, LKh/s$a;

    .line 2
    .line 3
    iget-object p0, p0, LKh/n;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, LKh/s$a;-><init>(Lzh/k;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LKh/s$a;->run()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
