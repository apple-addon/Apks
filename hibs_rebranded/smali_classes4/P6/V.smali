.class public LP6/V;
.super LP6/A;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/V$c;,
        LP6/V$b;
    }
.end annotation


# instance fields
.field public E:Landroid/content/Context;

.field public H:Landroid/view/View;

.field public I:Landroid/widget/Button;

.field public K:Landroidx/recyclerview/widget/RecyclerView;

.field public L:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
            ">;"
        }
    .end annotation
.end field

.field public M:Ljava/lang/Runnable;

.field public O:Ljava/lang/Runnable;

.field public Q:LP6/V$c;

.field public T:Landroid/view/View$OnClickListener;

.field public X:LP6/V$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const/16 v0, 0x61

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LP6/V;->E:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {p0}, LP6/V;->d0()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LP6/V;->c0()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic R(LP6/V;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/V;->l0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S(LP6/V;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/V;->m0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T(LP6/V;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V;->j0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U(LP6/V;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V;->i0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V(LP6/V;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V;->k0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic W(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, LP6/V;->h0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X(LP6/V;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V;->g0(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic Y(LP6/V;)LP6/V$c;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/V;->Q:LP6/V$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static a0(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const p0, 0x7f140169

    .line 8
    .line 9
    .line 10
    return p0

    .line 11
    :cond_0
    const p0, 0x7f14016a

    .line 12
    .line 13
    .line 14
    return p0
.end method

.method public static synthetic h0(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final Z(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LP6/V;->I:Landroid/widget/Button;

    .line 10
    .line 11
    const v3, 0x7f08048c

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LP6/V;->E:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0}, LP6/V;->f0()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    iget-object v1, p0, LP6/V;->L:LK6/a;

    .line 33
    .line 34
    invoke-virtual {v1}, LK6/b;->getDatas()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x7

    .line 45
    if-le v1, v2, :cond_1

    .line 46
    .line 47
    iget-object v1, p0, LP6/V;->E:Landroid/content/Context;

    .line 48
    .line 49
    const/high16 v2, 0x44070000    # 540.0f

    .line 50
    .line 51
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object v2, p0, LP6/V;->E:Landroid/content/Context;

    .line 59
    .line 60
    const/high16 v3, 0x42700000    # 60.0f

    .line 61
    .line 62
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    mul-int v2, v2, v1

    .line 67
    .line 68
    iget-object v1, p0, LP6/V;->E:Landroid/content/Context;

    .line 69
    .line 70
    const/high16 v3, 0x42d00000    # 104.0f

    .line 71
    .line 72
    invoke-static {v1, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v2, v1

    .line 77
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 78
    .line 79
    :cond_2
    :goto_0
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 80
    .line 81
    iget-object v2, p0, LP6/V;->E:Landroid/content/Context;

    .line 82
    .line 83
    invoke-static {v2}, Lcom/auraudio/music/tools/StatusBarUtil;->getStatusBarHeight(Landroid/content/Context;)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    add-int/2addr v1, v2

    .line 88
    iget-object v2, p0, LP6/V;->E:Landroid/content/Context;

    .line 89
    .line 90
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->getDeviceHeight(Landroid/content/Context;)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-le v1, v2, :cond_3

    .line 95
    .line 96
    iget-object v1, p0, LP6/V;->E:Landroid/content/Context;

    .line 97
    .line 98
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->getDeviceHeight(Landroid/content/Context;)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    iget-object v2, p0, LP6/V;->E:Landroid/content/Context;

    .line 103
    .line 104
    invoke-static {v2}, Lcom/auraudio/music/tools/StatusBarUtil;->getStatusBarHeight(Landroid/content/Context;)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    sub-int/2addr v1, v2

    .line 109
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 110
    .line 111
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    :goto_1
    invoke-virtual {p0}, LP6/V;->b0()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    mul-int/lit8 v1, v1, 0x2

    .line 120
    .line 121
    div-int/lit8 v1, v1, 0x5

    .line 122
    .line 123
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 124
    .line 125
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 126
    .line 127
    const/16 v2, 0x1c

    .line 128
    .line 129
    if-lt v1, v2, :cond_5

    .line 130
    .line 131
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-eqz v1, :cond_5

    .line 136
    .line 137
    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const/4 v3, 0x1

    .line 142
    invoke-static {v2, v3}, LP6/M;->a(Landroid/view/WindowManager$LayoutParams;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 146
    .line 147
    .line 148
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 149
    .line 150
    .line 151
    new-instance v0, LP6/N;

    .line 152
    .line 153
    invoke-direct {v0}, LP6/N;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 157
    .line 158
    .line 159
    :goto_2
    return-void
.end method

.method public final b0()I
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V;->E:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public final c0()V
    .locals 5

    .line 1
    iget-object v0, p0, LP6/V;->H:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a073f

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    iput-object v0, p0, LP6/V;->K:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    iget-object v0, p0, LP6/V;->H:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a0899

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v1, p0, LP6/V;->H:Landroid/view/View;

    .line 26
    .line 27
    const v2, 0x7f0a046a

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroid/widget/Button;

    .line 35
    .line 36
    iput-object v1, p0, LP6/V;->I:Landroid/widget/Button;

    .line 37
    .line 38
    new-instance v2, LP6/Q;

    .line 39
    .line 40
    invoke-direct {v2, p0}, LP6/Q;-><init>(LP6/V;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, LP6/V;->E:Landroid/content/Context;

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const v2, 0x7f130207

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LP6/V;->K:Landroidx/recyclerview/widget/RecyclerView;

    .line 63
    .line 64
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 65
    .line 66
    iget-object v2, p0, LP6/V;->E:Landroid/content/Context;

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    const/4 v4, 0x0

    .line 70
    invoke-direct {v1, v2, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 74
    .line 75
    .line 76
    new-instance v0, LP6/V$a;

    .line 77
    .line 78
    iget-object v1, p0, LP6/V;->E:Landroid/content/Context;

    .line 79
    .line 80
    new-instance v2, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    const v3, 0x7f0d01b1

    .line 86
    .line 87
    .line 88
    invoke-direct {v0, p0, v1, v3, v2}, LP6/V$a;-><init>(LP6/V;Landroid/content/Context;ILjava/util/List;)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, LP6/V;->L:LK6/a;

    .line 92
    .line 93
    iget-object v1, p0, LP6/V;->K:Landroidx/recyclerview/widget/RecyclerView;

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, LP6/V;->E:Landroid/content/Context;

    .line 99
    .line 100
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_0

    .line 105
    .line 106
    invoke-virtual {p0}, LP6/A;->s()Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, LP6/S;

    .line 111
    .line 112
    invoke-direct {v1, p0}, LP6/S;-><init>(LP6/V;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    :cond_0
    iget-object v0, p0, LP6/V;->H:Landroid/view/View;

    .line 119
    .line 120
    const v1, 0x7f0a01f4

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    if-eqz v0, :cond_1

    .line 128
    .line 129
    const/16 v1, 0x8

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    new-instance v1, LP6/T;

    .line 135
    .line 136
    invoke-direct {v1, p0}, LP6/T;-><init>(LP6/V;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    :cond_1
    return-void
.end method

.method public final d0()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V;->E:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, LP6/V;->f0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const v0, 0x7f0d00d7

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const v0, 0x7f0d00d8

    .line 21
    .line 22
    .line 23
    :goto_1
    invoke-virtual {p0, v0}, LP6/V;->e0(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final e0(I)V
    .locals 1

    .line 1
    new-instance v0, LP6/O;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/O;-><init>(LP6/V;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, LP6/P;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LP6/P;-><init>(LP6/V;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, LP6/A;->P(LP6/A$g;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, LP6/A;->n(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LP6/A;->s()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LP6/V;->H:Landroid/view/View;

    .line 29
    .line 30
    return-void
.end method

.method public final f0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LP6/V;->E:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0
.end method

.method public final g0(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V;->X:LP6/V$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, LP6/V$b;->a(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final synthetic i0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic j0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic k0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V;->T:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final l0()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V;->O:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final m0()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/V;->H:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a01cf

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, LP6/V;->Z(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LP6/V;->M:Ljava/lang/Runnable;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public n0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP6/V;->L:LK6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LP6/V;->L:LK6/a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LP6/V;->H:Landroid/view/View;

    .line 14
    .line 15
    const v0, 0x7f0a01cf

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, LP6/V;->Z(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public o0(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V;->O:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-void
.end method

.method public p0(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V;->M:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-void
.end method

.method public q0(LP6/V$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V;->X:LP6/V$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(LP6/V$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V;->Q:LP6/V$c;

    .line 2
    .line 3
    return-void
.end method

.method public setOnSearchClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V;->T:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public show()V
    .locals 0

    .line 1
    invoke-super {p0}, LP6/A;->show()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
