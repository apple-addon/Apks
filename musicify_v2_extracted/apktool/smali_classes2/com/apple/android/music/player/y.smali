.class public final synthetic Lcom/apple/android/music/player/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Z)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/y;->a:I

    .line 2
    .line 3
    iput-boolean p3, p0, Lcom/apple/android/music/player/y;->b:Z

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/player/y;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/apple/android/music/player/y;->b:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lw1/H;->a(Lw1/L;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/y;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lw0/M4;

    .line 18
    .line 19
    iget-object v0, p0, Lw0/M4;->d:Lz0/z0;

    .line 20
    .line 21
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/16 v1, 0x64

    .line 26
    .line 27
    int-to-float v1, v1

    .line 28
    mul-float/2addr v0, v1

    .line 29
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-float v0, v0

    .line 34
    const/high16 v1, 0x42c80000    # 100.0f

    .line 35
    .line 36
    div-float/2addr v0, v1

    .line 37
    invoke-static {v0}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0, p1}, Lw1/H;->p(Ljava/lang/String;Lw1/L;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, LSa/L;

    .line 45
    .line 46
    const/16 v1, 0x9

    .line 47
    .line 48
    invoke-direct {v0, p0, v1}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lw1/p;->i:Lw1/K;

    .line 52
    .line 53
    new-instance v1, Lw1/a;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v1, v2, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, p0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_0
    check-cast p1, LUd/c;

    .line 66
    .line 67
    const-string v0, "flexLine"

    .line 68
    .line 69
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-boolean v0, p0, Lcom/apple/android/music/player/y;->b:Z

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/music/player/y;->c:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, Lq8/o9;

    .line 79
    .line 80
    iget-object p0, p0, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 81
    .line 82
    iget p1, p1, LUd/c;->o:I

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const p1, 0x7f0a0743

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-nez p0, :cond_1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    const/4 p0, 0x0

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 101
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    nop

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
