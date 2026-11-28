.class public final synthetic Lcom/apple/android/music/utils/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LY0/e;

.field public final synthetic b:F

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:LV0/k;


# direct methods
.method public synthetic constructor <init>(LY0/e;FJJLV0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/a0;->a:LY0/e;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/utils/a0;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/utils/a0;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lcom/apple/android/music/utils/a0;->d:J

    .line 11
    .line 12
    iput-object p7, p0, Lcom/apple/android/music/utils/a0;->e:LV0/k;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/a0;->e:LV0/k;

    .line 2
    .line 3
    check-cast p1, LX0/e;

    .line 4
    .line 5
    const-string v1, "$this$onDrawBehind"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v1, p0, Lcom/apple/android/music/utils/a0;->b:F

    .line 11
    .line 12
    invoke-interface {p1, v1}, LO1/c;->A1(F)F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/utils/a0;->a:LY0/e;

    .line 17
    .line 18
    iget-object v3, v2, LY0/e;->a:LY0/h;

    .line 19
    .line 20
    iget v4, v3, LY0/h;->n:F

    .line 21
    .line 22
    cmpg-float v4, v4, v1

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iput v1, v3, LY0/h;->n:F

    .line 28
    .line 29
    iget-object v4, v3, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 30
    .line 31
    invoke-virtual {v4, v1}, Landroid/graphics/RenderNode;->setElevation(F)Z

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    iput-boolean v1, v2, LY0/e;->g:Z

    .line 36
    .line 37
    invoke-virtual {v2}, LY0/e;->a()V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-wide v4, v3, LY0/h;->o:J

    .line 41
    .line 42
    iget-wide v6, p0, Lcom/apple/android/music/utils/a0;->c:J

    .line 43
    .line 44
    invoke-static {v6, v7, v4, v5}, LV0/y;->c(JJ)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    iput-wide v6, v3, LY0/h;->o:J

    .line 51
    .line 52
    iget-object v1, v3, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 53
    .line 54
    invoke-static {v6, v7}, LF3/m;->L(J)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    invoke-virtual {v1, v4}, Landroid/graphics/RenderNode;->setAmbientShadowColor(I)Z

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-wide v4, v3, LY0/h;->p:J

    .line 62
    .line 63
    iget-wide v6, p0, Lcom/apple/android/music/utils/a0;->d:J

    .line 64
    .line 65
    invoke-static {v6, v7, v4, v5}, LV0/y;->c(JJ)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-nez p0, :cond_2

    .line 70
    .line 71
    iput-wide v6, v3, LY0/h;->p:J

    .line 72
    .line 73
    iget-object p0, v3, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 74
    .line 75
    invoke-static {v6, v7}, LF3/m;->L(J)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {p0, v1}, Landroid/graphics/RenderNode;->setSpotShadowColor(I)Z

    .line 80
    .line 81
    .line 82
    :cond_2
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 87
    .line 88
    .line 89
    move-result-wide v3

    .line 90
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-interface {v1}, LV0/x;->save()V

    .line 95
    .line 96
    .line 97
    :try_start_0
    iget-object v1, p0, LX0/a$b;->a:LX0/b;

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    invoke-virtual {v1, v0, v5}, LX0/b;->f(LV0/k;I)V

    .line 101
    .line 102
    .line 103
    invoke-static {p1, v2}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    invoke-static {p0, v3, v4}, LH/a;->i(LX0/a$b;J)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0

    .line 112
    :catchall_0
    move-exception p1

    .line 113
    invoke-static {p0, v3, v4}, LH/a;->i(LX0/a$b;J)V

    .line 114
    .line 115
    .line 116
    throw p1
.end method
