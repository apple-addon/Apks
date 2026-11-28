.class public final Lm1/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/b0;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroidx/compose/ui/platform/a$a$c;

.field public final synthetic e:I

.field public final synthetic f:Lm1/d0;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lm1/y0$a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Lm1/d0;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lm1/c0;->e:I

    .line 5
    .line 6
    iput-object p5, p0, Lm1/c0;->f:Lm1/d0;

    .line 7
    .line 8
    iput-object p6, p0, Lm1/c0;->g:Loi/l;

    .line 9
    .line 10
    iput p1, p0, Lm1/c0;->a:I

    .line 11
    .line 12
    iput p2, p0, Lm1/c0;->b:I

    .line 13
    .line 14
    iput-object p3, p0, Lm1/c0;->c:Ljava/util/Map;

    .line 15
    .line 16
    iput-object p4, p0, Lm1/c0;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/c0;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/c0;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final j()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/c0;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()V
    .locals 5

    .line 1
    iget-object v0, p0, Lm1/c0;->f:Lm1/d0;

    .line 2
    .line 3
    instance-of v1, v0, Lo1/L;

    .line 4
    .line 5
    iget-object v2, p0, Lm1/c0;->g:Loi/l;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lo1/L;

    .line 10
    .line 11
    iget-object p0, v0, Lo1/L;->x:Lm1/X;

    .line 12
    .line 13
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v1, Lm1/J0;

    .line 18
    .line 19
    invoke-interface {v0}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v0}, LO1/c;->getDensity()F

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-interface {v0}, LO1/c;->y1()F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget p0, p0, Lm1/c0;->e:I

    .line 32
    .line 33
    invoke-direct {v1, p0, v3, v4, v0}, Lm1/J0;-><init>(ILO1/n;FF)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final o()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lm1/H0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/c0;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 2
    .line 3
    return-object p0
.end method
