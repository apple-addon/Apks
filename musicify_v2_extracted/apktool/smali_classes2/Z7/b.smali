.class public final LZ7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ7/d$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZ7/d$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:LZ7/a;

.field public final synthetic d:Landroidx/paging/e0$a;

.field public final synthetic e:LZ7/d;


# direct methods
.method public constructor <init>(LZ7/d;IILZ7/a;Landroidx/paging/e0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ7/b;->e:LZ7/d;

    .line 5
    .line 6
    iput p2, p0, LZ7/b;->a:I

    .line 7
    .line 8
    iput p3, p0, LZ7/b;->b:I

    .line 9
    .line 10
    iput-object p4, p0, LZ7/b;->c:LZ7/a;

    .line 11
    .line 12
    iput-object p5, p0, LZ7/b;->d:Landroidx/paging/e0$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, LZ7/b;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget p1, p0, LZ7/b;->b:I

    .line 6
    .line 7
    sub-int/2addr p1, v0

    .line 8
    iget-object v0, p0, LZ7/b;->c:LZ7/a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-object p0, p0, LZ7/b;->e:LZ7/d;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {p0, v2, p1, v0, v1}, LZ7/d;->p(IILZ7/d$a;LI3/v;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p0, p0, LZ7/b;->d:Landroidx/paging/e0$a;

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, Landroidx/paging/e0$a;->b(ILjava/util/List;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
