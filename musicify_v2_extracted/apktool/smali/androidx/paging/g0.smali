.class public final Landroidx/paging/g0;
.super Landroidx/paging/e0$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/e0$c<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/paging/e0$d;

.field public final synthetic b:Landroidx/paging/e0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LNj/l;


# direct methods
.method public constructor <init>(Landroidx/paging/e0$d;Landroidx/paging/e0;LNj/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/g0;->a:Landroidx/paging/e0$d;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/g0;->b:Landroidx/paging/e0;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/paging/g0;->c:LNj/l;

    .line 6
    .line 7
    invoke-direct {p0}, Landroidx/paging/e0$c;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/paging/g0;->a:Landroidx/paging/e0$d;

    .line 7
    .line 8
    iget v0, v0, Landroidx/paging/e0$d;->a:I

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    move-object v4, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    iget-object v1, p0, Landroidx/paging/g0;->b:Landroidx/paging/e0;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroidx/paging/h;->d()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object p0, p0, Landroidx/paging/g0;->c:LNj/l;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    new-instance v5, Landroidx/paging/h$a;

    .line 31
    .line 32
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    invoke-direct/range {v5 .. v10}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v5}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    new-instance v2, Landroidx/paging/h$a;

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v1, v0

    .line 52
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    const/high16 v7, -0x80000000

    .line 57
    .line 58
    const/high16 v6, -0x80000000

    .line 59
    .line 60
    move-object v3, p1

    .line 61
    invoke-direct/range {v2 .. v7}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v2}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
