.class public final LT4/h0;
.super Landroidx/recyclerview/widget/m$b;
.source "MusicApp"


# instance fields
.field public final synthetic a:LT4/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT4/g0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LT4/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT4/g0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Landroidx/recyclerview/widget/m$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/m$e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public constructor <init>(LT4/g0;LT4/g0;Landroidx/recyclerview/widget/m$e;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/g0<",
            "Ljava/lang/Object;",
            ">;",
            "LT4/g0<",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/recyclerview/widget/m$e<",
            "Ljava/lang/Object;",
            ">;II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT4/h0;->a:LT4/g0;

    .line 2
    .line 3
    iput-object p2, p0, LT4/h0;->b:LT4/g0;

    .line 4
    .line 5
    iput-object p3, p0, LT4/h0;->c:Landroidx/recyclerview/widget/m$e;

    .line 6
    .line 7
    iput p4, p0, LT4/h0;->d:I

    .line 8
    .line 9
    iput p5, p0, LT4/h0;->e:I

    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/recyclerview/widget/m$b;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, LT4/h0;->a:LT4/g0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LT4/g0;->getItem(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LT4/h0;->b:LT4/g0;

    .line 8
    .line 9
    invoke-interface {v0, p2}, LT4/g0;->getItem(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object p0, p0, LT4/h0;->c:Landroidx/recyclerview/widget/m$e;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/m$e;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final b(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, LT4/h0;->a:LT4/g0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LT4/g0;->getItem(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LT4/h0;->b:LT4/g0;

    .line 8
    .line 9
    invoke-interface {v0, p2}, LT4/g0;->getItem(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object p0, p0, LT4/h0;->c:Landroidx/recyclerview/widget/m$e;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/m$e;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final c(II)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LT4/h0;->a:LT4/g0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LT4/g0;->getItem(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LT4/h0;->b:LT4/g0;

    .line 8
    .line 9
    invoke-interface {v0, p2}, LT4/g0;->getItem(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object p0, p0, LT4/h0;->c:Landroidx/recyclerview/widget/m$e;

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/m$e;->c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, LT4/h0;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LT4/h0;->d:I

    .line 2
    .line 3
    return p0
.end method
