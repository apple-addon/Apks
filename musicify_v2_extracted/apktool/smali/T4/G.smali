.class public final LT4/G;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/paging/W;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/W<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Landroidx/paging/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lu3/a;Landroidx/paging/W;)V
    .locals 1

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LT4/G;->a:Landroidx/paging/W;

    .line 10
    .line 11
    new-instance v0, Landroidx/paging/e;

    .line 12
    .line 13
    iget-object p2, p2, Landroidx/paging/W;->a:LQj/g;

    .line 14
    .line 15
    invoke-direct {v0, p2, p1}, Landroidx/paging/e;-><init>(LQj/g;Lu3/a;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LT4/G;->b:Landroidx/paging/e;

    .line 19
    .line 20
    return-void
.end method
