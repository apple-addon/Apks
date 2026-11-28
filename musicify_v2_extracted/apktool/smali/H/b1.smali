.class public final LH/b1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LH/a1;


# instance fields
.field public final a:Z

.field public final b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LO1/l;",
            "LO1/l;",
            "LI/E<",
            "LO1/l;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLoi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/p<",
            "-",
            "LO1/l;",
            "-",
            "LO1/l;",
            "+",
            "LI/E<",
            "LO1/l;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LH/b1;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LH/b1;->b:Loi/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LH/b1;->a:Z

    .line 2
    .line 3
    return p0
.end method

.method public final b(JJ)LI/E;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "LI/E<",
            "LO1/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LO1/l;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LO1/l;-><init>(J)V

    .line 4
    .line 5
    .line 6
    new-instance p1, LO1/l;

    .line 7
    .line 8
    invoke-direct {p1, p3, p4}, LO1/l;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LH/b1;->b:Loi/p;

    .line 12
    .line 13
    invoke-interface {p0, v0, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LI/E;

    .line 18
    .line 19
    return-object p0
.end method
