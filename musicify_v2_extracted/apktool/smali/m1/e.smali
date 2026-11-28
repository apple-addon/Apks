.class public final Lm1/e;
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

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lm1/y0$a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lm1/f;


# direct methods
.method public constructor <init>(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;Lm1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lm1/e;->e:Loi/l;

    .line 5
    .line 6
    iput-object p6, p0, Lm1/e;->f:Lm1/f;

    .line 7
    .line 8
    iput p1, p0, Lm1/e;->a:I

    .line 9
    .line 10
    iput p2, p0, Lm1/e;->b:I

    .line 11
    .line 12
    iput-object p3, p0, Lm1/e;->c:Ljava/util/Map;

    .line 13
    .line 14
    iput-object p4, p0, Lm1/e;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/e;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/e;->a:I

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
    iget-object p0, p0, Lm1/e;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()V
    .locals 1

    .line 1
    iget-object v0, p0, Lm1/e;->f:Lm1/f;

    .line 2
    .line 3
    iget-object v0, v0, Lm1/f;->a:Lo1/C;

    .line 4
    .line 5
    iget-object v0, v0, Lo1/L;->x:Lm1/X;

    .line 6
    .line 7
    iget-object p0, p0, Lm1/e;->e:Loi/l;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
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
    iget-object p0, p0, Lm1/e;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 2
    .line 3
    return-object p0
.end method
