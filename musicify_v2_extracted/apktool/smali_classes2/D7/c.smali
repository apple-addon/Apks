.class public final LD7/c;
.super Landroidx/paging/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/b0<",
        "Ljava/lang/Integer;",
        "LD7/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LD7/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LD7/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/paging/b0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LD7/c;->b:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Landroidx/paging/d0;)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final d(Landroidx/paging/b0$a;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Landroidx/paging/b0$b$b;

    .line 2
    .line 3
    iget-object v1, p0, LD7/c;->b:Ljava/util/List;

    .line 4
    .line 5
    const-string p0, "data"

    .line 6
    .line 7
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/high16 v4, -0x80000000

    .line 13
    .line 14
    const/high16 v5, -0x80000000

    .line 15
    .line 16
    invoke-direct/range {v0 .. v5}, Landroidx/paging/b0$b$b;-><init>(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
