.class public final LUb/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/r0;


# direct methods
.method public constructor <init>(Ljava/util/List;IILjava/util/Map;Lz0/r0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/c;",
            ">;II",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;",
            "Lz0/r0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUb/m;->a:Ljava/util/List;

    .line 5
    .line 6
    iput p2, p0, LUb/m;->b:I

    .line 7
    .line 8
    iput p3, p0, LUb/m;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LUb/m;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, LUb/m;->e:Lz0/r0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, LUb/m;->e:Lz0/r0;

    .line 27
    .line 28
    invoke-interface {p1}, Lz0/r0;->p()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget v2, p0, LUb/m;->b:I

    .line 33
    .line 34
    iget v3, p0, LUb/m;->c:I

    .line 35
    .line 36
    iget-object v0, p0, LUb/m;->a:Ljava/util/List;

    .line 37
    .line 38
    iget-object v4, p0, LUb/m;->d:Ljava/util/Map;

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-static/range {v0 .. v6}, LUb/p;->d(Ljava/util/List;IIILjava/util/Map;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
