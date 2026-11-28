.class public final synthetic LBa/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LBa/C$d;ILm1/A;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LBa/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/x;->c:Ljava/lang/Object;

    iput p2, p0, LBa/x;->b:I

    iput-object p3, p0, LBa/x;->d:Ljava/lang/Object;

    iput-object p4, p0, LBa/x;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/Z;LJ4/c;Lq8/xb;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LBa/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/x;->c:Ljava/lang/Object;

    iput-object p2, p0, LBa/x;->d:Ljava/lang/Object;

    iput-object p3, p0, LBa/x;->e:Ljava/lang/Object;

    iput p4, p0, LBa/x;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LBa/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroid/view/View;

    .line 7
    .line 8
    iget-object v0, p0, LBa/x;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/player/fragment/Z;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LBa/x;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, LJ4/c;

    .line 22
    .line 23
    invoke-virtual {v1}, LJ4/c;->run()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LBa/x;->e:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Lq8/xb;

    .line 29
    .line 30
    iget-object v1, v1, Lq8/xb;->X:Landroid/widget/LinearLayout;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    neg-int p1, p1

    .line 41
    iget p0, p0, LBa/x;->b:I

    .line 42
    .line 43
    sub-int/2addr p1, p0

    .line 44
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 45
    .line 46
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 47
    .line 48
    iget-object v0, v0, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {p0, v0, p1, v2}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_0
    check-cast p1, Lm1/A;

    .line 57
    .line 58
    const-string v0, "lc"

    .line 59
    .line 60
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, LBa/x;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, LBa/C$d;

    .line 66
    .line 67
    iget-object v0, v0, LBa/C$d;->d:Loi/l;

    .line 68
    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_0
    iget v0, p0, LBa/x;->b:I

    .line 75
    .line 76
    if-nez v0, :cond_1

    .line 77
    .line 78
    iget-object v0, p0, LBa/x;->d:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lm1/A;

    .line 81
    .line 82
    if-eqz v0, :cond_1

    .line 83
    .line 84
    invoke-interface {v0}, Lm1/A;->b()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    const/4 v2, 0x1

    .line 89
    if-ne v1, v2, :cond_1

    .line 90
    .line 91
    const-wide/16 v1, 0x0

    .line 92
    .line 93
    invoke-interface {p1, v1, v2}, Lm1/A;->y(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    invoke-interface {p1}, Lm1/A;->a()J

    .line 98
    .line 99
    .line 100
    move-result-wide v5

    .line 101
    invoke-static {v5, v6}, LO1/m;->c(J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    invoke-static {v3, v4, v5, v6}, LL0/a;->e(JJ)LU0/d;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-interface {v0, v1, v2}, Lm1/A;->y(J)J

    .line 110
    .line 111
    .line 112
    move-result-wide v1

    .line 113
    invoke-interface {v0}, Lm1/A;->a()J

    .line 114
    .line 115
    .line 116
    move-result-wide v3

    .line 117
    invoke-static {v3, v4}, LO1/m;->c(J)J

    .line 118
    .line 119
    .line 120
    move-result-wide v3

    .line 121
    invoke-static {v1, v2, v3, v4}, LL0/a;->e(JJ)LU0/d;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p1, v0}, LU0/d;->i(LU0/d;)Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iget-object p0, p0, LBa/x;->e:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p0, Lz0/t0;

    .line 136
    .line 137
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
