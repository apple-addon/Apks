.class public final synthetic Lmh/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lmh/B;


# instance fields
.field public final synthetic a:Lmh/k;


# direct methods
.method public synthetic constructor <init>(Lmh/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmh/j;->a:Lmh/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()V
    .locals 3

    .line 1
    iget-object p0, p0, Lmh/j;->a:Lmh/k;

    .line 2
    .line 3
    invoke-static {p0}, Lmh/m;->e(Lmh/k;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v1, 0x20

    .line 12
    .line 13
    if-ge v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lmh/k;->k0:Ljava/util/List;

    .line 17
    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 19
    .line 20
    instance-of v1, v0, Ljava/util/Collection;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, Ljava/util/Collection;

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lmh/g;

    .line 49
    .line 50
    iget-object v1, v1, Lmh/g;->d:Landroid/view/WindowId;

    .line 51
    .line 52
    iget-object v2, p0, Lmh/k;->j0:Landroid/view/WindowId;

    .line 53
    .line 54
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    :goto_0
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    return-void
.end method
