.class public final LU1/q$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU1/q;->b(LU1/G;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lm1/Z;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LU1/q;

.field public final synthetic c:LU1/G;


# direct methods
.method public constructor <init>(Ljava/util/List;LU1/q;LU1/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;",
            "LU1/q;",
            "LU1/G;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LU1/q$a;->a:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, LU1/q$a;->b:LU1/q;

    .line 4
    .line 5
    iput-object p3, p0, LU1/q$a;->c:LU1/G;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LU1/q$a;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    iget-object v3, p0, LU1/q$a;->b:LU1/q;

    .line 9
    .line 10
    if-ge v2, v1, :cond_2

    .line 11
    .line 12
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    check-cast v4, Lm1/Z;

    .line 17
    .line 18
    invoke-interface {v4}, Lm1/u;->d()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    instance-of v5, v4, LU1/m;

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    check-cast v4, LU1/m;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v4, 0x0

    .line 30
    :goto_1
    if-eqz v4, :cond_1

    .line 31
    .line 32
    iget-object v5, v3, LU1/q;->a:LU1/n;

    .line 33
    .line 34
    iget-object v6, v4, LU1/m;->a:LU1/g;

    .line 35
    .line 36
    invoke-virtual {v5, v6}, LU1/j;->b(LU1/D;)LY1/f;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    new-instance v7, LU1/f;

    .line 41
    .line 42
    iget-object v6, v6, LU1/g;->c:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-direct {v7, v6, v5}, LU1/f;-><init>(Ljava/lang/Object;LY1/f;)V

    .line 45
    .line 46
    .line 47
    iget-object v5, v4, LU1/m;->b:Loi/l;

    .line 48
    .line 49
    invoke-interface {v5, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v3, v3, LU1/q;->f:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    iget-object v0, v3, LU1/q;->a:LU1/n;

    .line 61
    .line 62
    iget-object p0, p0, LU1/q$a;->c:LU1/G;

    .line 63
    .line 64
    invoke-virtual {v0, p0}, LU1/j;->a(LU1/G;)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
