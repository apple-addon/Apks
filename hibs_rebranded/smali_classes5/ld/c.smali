.class public Lld/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lld/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lld/b;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public b:Lhd/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhd/e<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lhd/e;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhd/e<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lld/c;->b:Lhd/e;

    .line 5
    .line 6
    iput-object p2, p0, Lld/c;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Lhd/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lld/c;->b:Lhd/e;

    .line 2
    .line 3
    iget-object v1, p0, Lld/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lhd/e;->a(Ljava/lang/Object;)Lhd/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public b()Lhd/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lld/c;->b:Lhd/e;

    .line 2
    .line 3
    iget-object v1, p0, Lld/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lhd/e;->p(Ljava/lang/Object;)Lhd/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public c(JLjava/util/concurrent/TimeUnit;)Lhd/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lld/c;->b:Lhd/e;

    .line 2
    .line 3
    iget-object v1, p0, Lld/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2, p3}, Lhd/e;->q(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)Lhd/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
