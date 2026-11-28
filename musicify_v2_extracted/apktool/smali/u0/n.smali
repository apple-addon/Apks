.class public final synthetic Lu0/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lu0/m;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/internal/C;

.field public final synthetic d:Lkotlin/jvm/internal/C;


# direct methods
.method public synthetic constructor <init>(Lu0/m;ZLkotlin/jvm/internal/C;Lkotlin/jvm/internal/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu0/n;->a:Lu0/m;

    .line 5
    .line 6
    iput-boolean p2, p0, Lu0/n;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lu0/n;->c:Lkotlin/jvm/internal/C;

    .line 9
    .line 10
    iput-object p4, p0, Lu0/n;->d:Lkotlin/jvm/internal/C;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lu0/n;->a:Lu0/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lu0/m;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x0

    .line 9
    iget-object v4, v0, Lu0/m;->a:LNj/G;

    .line 10
    .line 11
    iget-object v5, v0, Lu0/m;->h:Lz0/z0;

    .line 12
    .line 13
    iget-boolean v6, p0, Lu0/n;->b:Z

    .line 14
    .line 15
    if-eq v1, v6, :cond_1

    .line 16
    .line 17
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v7, v0, Lu0/m;->d:Lz0/C0;

    .line 22
    .line 23
    invoke-virtual {v7, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, v0, Lu0/m;->f:Lz0/z0;

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    invoke-virtual {v1, v7}, Lz0/p1;->o(F)V

    .line 30
    .line 31
    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    invoke-virtual {v5}, Lz0/p1;->a()F

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    :cond_0
    new-instance v1, Lu0/l;

    .line 39
    .line 40
    invoke-direct {v1, v0, v7, v3}, Lu0/l;-><init>(Lu0/m;FLkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v4, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v1, p0, Lu0/n;->c:Lkotlin/jvm/internal/C;

    .line 47
    .line 48
    iget v1, v1, Lkotlin/jvm/internal/C;->a:F

    .line 49
    .line 50
    iget-object v6, v0, Lu0/m;->g:Lz0/z0;

    .line 51
    .line 52
    invoke-virtual {v6, v1}, Lz0/p1;->o(F)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lu0/n;->d:Lkotlin/jvm/internal/C;

    .line 56
    .line 57
    iget p0, p0, Lkotlin/jvm/internal/C;->a:F

    .line 58
    .line 59
    invoke-virtual {v5}, Lz0/p1;->a()F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    cmpg-float v1, v1, p0

    .line 64
    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-virtual {v5, p0}, Lz0/p1;->o(F)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Lu0/m;->b()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    new-instance v1, Lu0/l;

    .line 78
    .line 79
    invoke-direct {v1, v0, p0, v3}, Lu0/l;-><init>(Lu0/m;FLkotlin/coroutines/Continuation;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v4, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
