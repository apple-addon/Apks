.class public final synthetic LV/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lz0/t0;Ljava/util/ArrayList;Ljava/util/List;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/G;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, LV/G;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, LV/G;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iput-boolean p4, p0, LV/G;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lm1/y0$a;

    .line 3
    .line 4
    iget-object v1, p0, LV/G;->b:Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object v2, p0, LV/G;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iput-boolean v0, p1, Lm1/y0$a;->a:Z

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    move v5, v4

    .line 16
    :goto_0
    iget-boolean v6, p0, LV/G;->d:Z

    .line 17
    .line 18
    if-ge v5, v3, :cond_0

    .line 19
    .line 20
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    check-cast v7, LV/I;

    .line 25
    .line 26
    invoke-virtual {v7, p1, v6}, LV/I;->p(Lm1/y0$a;Z)V

    .line 27
    .line 28
    .line 29
    add-int/2addr v5, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v1, v2

    .line 32
    check-cast v1, Ljava/util/Collection;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    move v3, v4

    .line 39
    :goto_1
    if-ge v3, v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, LV/I;

    .line 46
    .line 47
    invoke-virtual {v5, p1, v6}, LV/I;->p(Lm1/y0$a;Z)V

    .line 48
    .line 49
    .line 50
    add-int/2addr v3, v0

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    iput-boolean v4, p1, Lm1/y0$a;->a:Z

    .line 55
    .line 56
    iget-object p0, p0, LV/G;->a:Lz0/t0;

    .line 57
    .line 58
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
