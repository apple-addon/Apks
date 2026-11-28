.class public final Lm1/y;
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


# direct methods
.method public constructor <init>(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lm1/y;->a:I

    .line 5
    .line 6
    iput p2, p0, Lm1/y;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lm1/y;->c:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p4, p0, Lm1/y;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/y;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/y;->a:I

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
    iget-object p0, p0, Lm1/y;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()V
    .locals 0

    .line 1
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
    iget-object p0, p0, Lm1/y;->d:Landroidx/compose/ui/platform/a$a$c;

    .line 2
    .line 3
    return-object p0
.end method
