.class public final Lm1/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Landroidx/compose/ui/platform/a$a$c;

.field public final synthetic e:Lm1/P$c;

.field public final synthetic f:Lm1/P;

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
.method public constructor <init>(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Lm1/P$c;Lm1/P;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lm1/Q;->a:I

    .line 5
    .line 6
    iput p2, p0, Lm1/Q;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lm1/Q;->c:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p4, p0, Lm1/Q;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 11
    .line 12
    iput-object p5, p0, Lm1/Q;->e:Lm1/P$c;

    .line 13
    .line 14
    iput-object p6, p0, Lm1/Q;->f:Lm1/P;

    .line 15
    .line 16
    iput-object p7, p0, Lm1/Q;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/Q;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/Q;->a:I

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
    iget-object p0, p0, Lm1/Q;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/Q;->e:Lm1/P$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm1/P$c;->k0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lm1/Q;->g:Loi/l;

    .line 8
    .line 9
    iget-object p0, p0, Lm1/Q;->f:Lm1/P;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 14
    .line 15
    iget-object v0, v0, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v0, v0, Lo1/b0;->c:Lo1/v;

    .line 18
    .line 19
    iget-object v0, v0, Lo1/v;->A0:Lo1/v$a;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p0, v0, Lo1/L;->x:Lm1/X;

    .line 24
    .line 25
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p0, p0, Lm1/P;->a:Lo1/E;

    .line 30
    .line 31
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 32
    .line 33
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 34
    .line 35
    iget-object p0, p0, Lo1/L;->x:Lm1/X;

    .line 36
    .line 37
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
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
    iget-object p0, p0, Lm1/Q;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 2
    .line 3
    return-object p0
.end method
