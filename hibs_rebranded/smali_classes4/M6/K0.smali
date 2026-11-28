.class public LM6/K0;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/z$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/K0$m;,
        LM6/K0$r;,
        LM6/K0$n;,
        LM6/K0$p;,
        LM6/K0$q;,
        LM6/K0$l;,
        LM6/K0$o;
    }
.end annotation


# static fields
.field public static final I:Ljava/lang/String; = "HiByLinkFragment2"

.field public static final K:I = 0xe56


# instance fields
.field public C:Landroid/view/View;

.field public D:Landroid/view/View;

.field public E:Ljava/lang/String;

.field public H:Landroid/os/Handler;

.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Landroidx/recyclerview/widget/RecyclerView;

.field public d:Landroid/view/View;

.field public e:Landroid/view/View;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/Button;

.field public h:Lcom/kyleduo/switchbutton/SwitchButton;

.field public i:Lcom/kyleduo/switchbutton/SwitchButton;

.field public j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public l:Landroid/widget/LinearLayout;

.field public m:LM6/K0$m;

.field public n:LM6/K0$m;

.field public o:LM6/K0$m;

.field public p:Lcom/wang/avi/AVLoadingIndicatorView;

.field public q:Lt5/z;

.field public r:Landroid/app/Activity;

.field public s:LM6/K0$l;

.field public final t:I

.field public final u:I

.field public final v:I

.field public w:I

.field public x:I

.field public y:Ljava/lang/String;

.field public z:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LM6/K0;->t:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, LM6/K0;->u:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    iput v1, p0, LM6/K0;->v:I

    .line 12
    .line 13
    iput v0, p0, LM6/K0;->w:I

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    iput-object v0, p0, LM6/K0;->y:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, LM6/K0;->E:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Landroid/os/Handler;

    .line 23
    .line 24
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, LM6/K0$e;

    .line 29
    .line 30
    invoke-direct {v2, p0}, LM6/K0$e;-><init>(LM6/K0;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LM6/K0;->H:Landroid/os/Handler;

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic A1(LM6/K0;LM6/K0$n;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LM6/K0;->l2(LM6/K0$n;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/K0;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(LM6/K0;)LM6/K0$m;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->o:LM6/K0$m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(LM6/K0;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->D:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(LM6/K0;)Lcom/wang/avi/AVLoadingIndicatorView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->p:Lcom/wang/avi/AVLoadingIndicatorView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(LM6/K0;)Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(LM6/K0;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic M1(LM6/K0;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K0;->u2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(LM6/K0;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K0;->q2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O1(LM6/K0;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/K0;->w:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic P1(LM6/K0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K0;->w2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(LM6/K0;)Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S1(LM6/K0;)Lt5/z;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->q:Lt5/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T1(LM6/K0;)LM6/K0$m;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->m:LM6/K0$m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic U1(LM6/K0;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->z:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic V1(LM6/K0;)LM6/K0$m;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->n:LM6/K0$m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic W1(LM6/K0;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K0;->C:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method private c2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, "isExternalPlay"

    .line 17
    .line 18
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0, v0}, LM6/K0;->u2(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, LM6/K0;->d:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LM6/K0;->d:Landroid/view/View;

    .line 34
    .line 35
    new-instance v1, LM6/K0$a;

    .line 36
    .line 37
    invoke-direct {v1, p0}, LM6/K0$a;-><init>(LM6/K0;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method private h2()V
    .locals 5

    .line 1
    new-instance v0, LM6/K0$m;

    .line 2
    .line 3
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1}, LM6/K0$m;-><init>(LM6/K0;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/K0;->m:LM6/K0$m;

    .line 11
    .line 12
    new-instance v0, LM6/K0$m;

    .line 13
    .line 14
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, p0, v1}, LM6/K0$m;-><init>(LM6/K0;Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LM6/K0;->n:LM6/K0$m;

    .line 22
    .line 23
    new-instance v0, LM6/K0$m;

    .line 24
    .line 25
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, p0, v1}, LM6/K0$m;-><init>(LM6/K0;Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LM6/K0;->o:LM6/K0$m;

    .line 33
    .line 34
    iget-object v0, p0, LM6/K0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LM6/K0;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LM6/K0;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 48
    .line 49
    .line 50
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 51
    .line 52
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-direct {v0, v2}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setSmoothScrollbarEnabled(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->setAutoMeasureEnabled(Z)V

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, LM6/K0;->m:LM6/K0$m;

    .line 66
    .line 67
    new-instance v3, LM6/K0$f;

    .line 68
    .line 69
    invoke-direct {v3, p0}, LM6/K0$f;-><init>(LM6/K0;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v3}, LM6/K0$m;->setOnRecyclerViewItemClickListener(LM6/K0$p;)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, LM6/K0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 76
    .line 77
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LM6/K0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, LM6/K0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, LM6/K0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 92
    .line 93
    iget-object v3, p0, LM6/K0;->m:LM6/K0$m;

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 99
    .line 100
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-direct {v0, v3}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setSmoothScrollbarEnabled(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->setAutoMeasureEnabled(Z)V

    .line 111
    .line 112
    .line 113
    iget-object v3, p0, LM6/K0;->n:LM6/K0$m;

    .line 114
    .line 115
    new-instance v4, LM6/K0$g;

    .line 116
    .line 117
    invoke-direct {v4, p0}, LM6/K0$g;-><init>(LM6/K0;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v4}, LM6/K0$m;->setOnRecyclerViewItemClickListener(LM6/K0$p;)V

    .line 121
    .line 122
    .line 123
    iget-object v3, p0, LM6/K0;->n:LM6/K0$m;

    .line 124
    .line 125
    new-instance v4, LM6/K0$h;

    .line 126
    .line 127
    invoke-direct {v4, p0}, LM6/K0$h;-><init>(LM6/K0;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3, v4}, LM6/K0$m;->setOnRecyclerViewItemLongClickListener(LM6/K0$q;)V

    .line 131
    .line 132
    .line 133
    iget-object v3, p0, LM6/K0;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 134
    .line 135
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, LM6/K0;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, LM6/K0;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 144
    .line 145
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 146
    .line 147
    .line 148
    iget-object v0, p0, LM6/K0;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 149
    .line 150
    iget-object v3, p0, LM6/K0;->n:LM6/K0$m;

    .line 151
    .line 152
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 153
    .line 154
    .line 155
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 156
    .line 157
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-direct {v0, v3}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setSmoothScrollbarEnabled(Z)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->setAutoMeasureEnabled(Z)V

    .line 168
    .line 169
    .line 170
    iget-object v3, p0, LM6/K0;->o:LM6/K0$m;

    .line 171
    .line 172
    new-instance v4, LM6/K0$i;

    .line 173
    .line 174
    invoke-direct {v4, p0}, LM6/K0$i;-><init>(LM6/K0;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3, v4}, LM6/K0$m;->setOnRecyclerViewItemClickListener(LM6/K0$p;)V

    .line 178
    .line 179
    .line 180
    iget-object v3, p0, LM6/K0;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 181
    .line 182
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 183
    .line 184
    .line 185
    iget-object v0, p0, LM6/K0;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 186
    .line 187
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, LM6/K0;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 191
    .line 192
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, LM6/K0;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 196
    .line 197
    iget-object v1, p0, LM6/K0;->o:LM6/K0$m;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 200
    .line 201
    .line 202
    return-void
.end method

.method private i2()V
    .locals 5

    .line 1
    const-string v0, "hibylink_client"

    .line 2
    .line 3
    iget-object v1, p0, LM6/K0;->E:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    const-string v3, "HL_SERVER_START"

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v3, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const-string v0, "hibylink_server"

    .line 59
    .line 60
    iget-object v4, p0, LM6/K0;->E:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v0, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_1

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v0, v3, v1, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 91
    .line 92
    .line 93
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_1

    .line 102
    .line 103
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0, v2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 108
    .line 109
    .line 110
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    .line 111
    .line 112
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-object v0, p0, LM6/K0;->q:Lt5/z;

    .line 116
    .line 117
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v0, p0, v1}, Lt5/z;->setView(Lt5/z$a;Landroid/app/Activity;)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a06f0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iput-object v0, p0, LM6/K0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    const v0, 0x7f0a06f1

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iput-object v0, p0, LM6/K0;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    const v0, 0x7f0a06ef

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    iput-object v0, p0, LM6/K0;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    const v0, 0x7f0a0127

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/Button;

    .line 42
    .line 43
    iput-object v0, p0, LM6/K0;->g:Landroid/widget/Button;

    .line 44
    .line 45
    new-instance v1, LM6/G0;

    .line 46
    .line 47
    invoke-direct {v1, p0}, LM6/G0;-><init>(LM6/K0;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    const v0, 0x7f0a0065

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 61
    .line 62
    iput-object v0, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 63
    .line 64
    const v0, 0x7f0a03a8

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/LinearLayout;

    .line 72
    .line 73
    iput-object v0, p0, LM6/K0;->l:Landroid/widget/LinearLayout;

    .line 74
    .line 75
    const v0, 0x7f0a03ab

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/wang/avi/AVLoadingIndicatorView;

    .line 83
    .line 84
    iput-object v0, p0, LM6/K0;->p:Lcom/wang/avi/AVLoadingIndicatorView;

    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    invoke-virtual {v0, v1}, Lcom/wang/avi/AVLoadingIndicatorView;->setIndicatorColor(I)V

    .line 103
    .line 104
    .line 105
    const v0, 0x7f0a072f

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p0, LM6/K0;->e:Landroid/view/View;

    .line 113
    .line 114
    const v0, 0x7f0a03b5

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 122
    .line 123
    iput-object v0, p0, LM6/K0;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 124
    .line 125
    const v0, 0x7f0a03b6

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-object v0, p0, LM6/K0;->d:Landroid/view/View;

    .line 133
    .line 134
    new-instance v1, LM6/K0$r;

    .line 135
    .line 136
    const/4 v2, 0x0

    .line 137
    invoke-direct {v1, p0, v2}, LM6/K0$r;-><init>(LM6/K0;LM6/K0$a;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, LM6/K0;->d:Landroid/view/View;

    .line 144
    .line 145
    const v1, 0x7f13013f

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, LM6/K0;->d:Landroid/view/View;

    .line 156
    .line 157
    const/4 v1, 0x1

    .line 158
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 159
    .line 160
    .line 161
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkClient()Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    const/16 v1, 0x8

    .line 166
    .line 167
    const/4 v2, 0x0

    .line 168
    if-eqz v0, :cond_0

    .line 169
    .line 170
    iget-object v0, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 171
    .line 172
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_0
    iget-object v0, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 179
    .line 180
    .line 181
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkServer()Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-nez v0, :cond_1

    .line 186
    .line 187
    iget-object v0, p0, LM6/K0;->e:Landroid/view/View;

    .line 188
    .line 189
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_1
    iget-object v0, p0, LM6/K0;->e:Landroid/view/View;

    .line 194
    .line 195
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 196
    .line 197
    .line 198
    :goto_1
    const v0, 0x7f0a0481

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iput-object v0, p0, LM6/K0;->z:Landroid/view/View;

    .line 206
    .line 207
    const v0, 0x7f0a0485

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    iput-object v0, p0, LM6/K0;->C:Landroid/view/View;

    .line 215
    .line 216
    const v0, 0x7f0a047d

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    iput-object v0, p0, LM6/K0;->D:Landroid/view/View;

    .line 224
    .line 225
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    iget-object v1, p0, LM6/K0;->g:Landroid/widget/Button;

    .line 230
    .line 231
    const v3, 0x7f08048b

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 235
    .line 236
    .line 237
    const v0, 0x7f0a0459

    .line 238
    .line 239
    .line 240
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    check-cast p1, Landroid/widget/ImageView;

    .line 245
    .line 246
    iput-object p1, p0, LM6/K0;->f:Landroid/widget/ImageView;

    .line 247
    .line 248
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    const/4 v0, 0x4

    .line 257
    if-ne p1, v0, :cond_2

    .line 258
    .line 259
    iget-object p1, p0, LM6/K0;->f:Landroid/widget/ImageView;

    .line 260
    .line 261
    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 262
    .line 263
    .line 264
    :cond_2
    return-void
.end method

.method private synthetic n2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/K0;->q:Lt5/z;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/z;->onClickSearchDeviceButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic o2()V
    .locals 4

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/event/ScanEvent;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/smartplayer/event/ScanEvent;-><init>(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic t1(LM6/K0;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K0;->p2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/K0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/K0;->j2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/K0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/K0;->m2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1()V
    .locals 0

    .line 1
    invoke-static {}, LM6/K0;->o2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/K0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/K0;->n2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/K0;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/K0;->k2(Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public B0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isHidden()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public C0(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LM6/E0;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LM6/E0;-><init>(LM6/K0;Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public K0(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LM6/K0$b;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LM6/K0$b;-><init>(LM6/K0;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public S0()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v2, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v2, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, LM6/K0;->g:Landroid/widget/Button;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, LM6/K0;->g:Landroid/widget/Button;

    .line 37
    .line 38
    const v2, 0x7f08048b

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object v0, p0, LM6/K0;->m:LM6/K0$m;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 49
    .line 50
    .line 51
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v1, 0x4

    .line 60
    if-ne v0, v1, :cond_4

    .line 61
    .line 62
    iget-object v0, p0, LM6/K0;->f:Landroid/widget/ImageView;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    iget-object v0, p0, LM6/K0;->f:Landroid/widget/ImageView;

    .line 70
    .line 71
    const/16 v1, 0x8

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    :goto_0
    return-void
.end method

.method public final X1()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LM6/J0;

    .line 18
    .line 19
    invoke-direct {v1, p0}, LM6/J0;-><init>(LM6/K0;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v2, 0x64

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lp5/a;->d()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public Z0(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LM6/K0$k;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LM6/K0$k;-><init>(LM6/K0;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final Z1()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K0;->r:Landroid/app/Activity;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a2()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBleEnable(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, ""

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadHiByLinkServerBt()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getBtAddressByReflection()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/lit8 v2, v2, -0x5

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v2, ":"

    .line 44
    .line 45
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_0
    return-object v1
.end method

.method public final b2()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->getWifiState()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x3

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lr5/A;->d(Landroid/content/Context;)Lr5/A;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lr5/A;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lr5/A;->d(Landroid/content/Context;)Lr5/A;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, LM6/K0;->r:Landroid/app/Activity;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lr5/A;->e(Landroid/content/Context;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/WifiServer;->getSimpleWifiIP(Landroid/content/Context;Z)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const-string v0, ""

    .line 52
    .line 53
    :goto_0
    return-object v0
.end method

.method public final e2()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    new-instance v1, LM6/H0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM6/H0;-><init>(LM6/K0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LM6/K0$n;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LM6/K0$n;-><init>(LM6/K0;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 17
    .line 18
    new-instance v2, LM6/I0;

    .line 19
    .line 20
    invoke-direct {v2, p0, v0}, LM6/I0;-><init>(LM6/K0;LM6/K0$n;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final f2()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "HL_SERVER_START"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v3}, LM6/K0;->r2(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0, v3}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-virtual {p0, v0}, LM6/K0;->u2(Z)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, LM6/F0;

    .line 42
    .line 43
    invoke-direct {v1, p0}, LM6/F0;-><init>(LM6/K0;)V

    .line 44
    .line 45
    .line 46
    const-wide/16 v4, 0x64

    .line 47
    .line 48
    invoke-virtual {v0, v1, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v3}, LM6/K0;->u2(Z)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object v0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0, v0}, LM6/K0;->C0(Z)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public g0(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LM6/K0$j;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, LM6/K0$j;-><init>(LM6/K0;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final g2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 8
    .line 9
    iget-object v0, p0, LM6/K0;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LM6/K0;->e2()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LM6/K0;->f2()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public i1(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LM6/K0$c;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LM6/K0$c;-><init>(LM6/K0;Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final synthetic j2()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LM6/K0;->r2(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final synthetic k2(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p2, :cond_3

    .line 11
    .line 12
    iget p2, p0, LM6/K0;->w:I

    .line 13
    .line 14
    if-nez p2, :cond_2

    .line 15
    .line 16
    iput p1, p0, LM6/K0;->w:I

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkServer()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    iget-object p2, p0, LM6/K0;->e:Landroid/view/View;

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p2, p0, LM6/K0;->q:Lt5/z;

    .line 32
    .line 33
    invoke-interface {p2, p1}, Lt5/z;->onClickHiByLinkSwitch(Z)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const-string v1, "is_sliding_window_enabled"

    .line 45
    .line 46
    invoke-virtual {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p1, v1, v0, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance p2, LH4/D;

    .line 68
    .line 69
    sget-object v1, LH4/D;->D:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {p2, v1, v0}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkIsDisconnect()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    iget-object p1, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, LM6/K0;->H:Landroid/os/Handler;

    .line 97
    .line 98
    const/4 p2, 0x2

    .line 99
    const-wide/16 v0, 0x320

    .line 100
    .line 101
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    invoke-virtual {p0, v0}, LM6/K0;->r2(Z)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    invoke-virtual {p0}, LM6/K0;->X1()V

    .line 110
    .line 111
    .line 112
    iget p2, p0, LM6/K0;->w:I

    .line 113
    .line 114
    if-ne p2, p1, :cond_4

    .line 115
    .line 116
    iput v0, p0, LM6/K0;->w:I

    .line 117
    .line 118
    iget-object p1, p0, LM6/K0;->q:Lt5/z;

    .line 119
    .line 120
    invoke-interface {p1, v0}, Lt5/z;->onClickHiByLinkSwitch(Z)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkServer()Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_4

    .line 128
    .line 129
    iget-object p1, p0, LM6/K0;->e:Landroid/view/View;

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    :cond_4
    :goto_0
    return-void
.end method

.method public final synthetic l2(LM6/K0$n;Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string v0, "HL_SERVER_START"

    .line 6
    .line 7
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p2, v0, p3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LM6/K0;->X1()V

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x2

    .line 18
    const/4 v0, 0x0

    .line 19
    if-eqz p3, :cond_3

    .line 20
    .line 21
    iget p1, p0, LM6/K0;->w:I

    .line 22
    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    iput p2, p0, LM6/K0;->w:I

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const-string p3, "is_sliding_window_enabled"

    .line 36
    .line 37
    invoke-virtual {p1, p3, p2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1, p3, v0, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance p2, LH4/D;

    .line 59
    .line 60
    sget-object p3, LH4/D;->D:Ljava/lang/String;

    .line 61
    .line 62
    invoke-direct {p2, p3, v0}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_1

    .line 73
    .line 74
    const/4 p1, 0x1

    .line 75
    invoke-virtual {p0, p1}, LM6/K0;->q2(Z)V

    .line 76
    .line 77
    .line 78
    new-instance p1, Landroid/content/Intent;

    .line 79
    .line 80
    const-string p2, "android.bluetooth.adapter.action.REQUEST_ENABLE"

    .line 81
    .line 82
    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const/16 p2, 0xe56

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const p2, 0x7f1304fe

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    const p3, 0x7f130508

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, p3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    new-instance v0, LM6/K0$d;

    .line 110
    .line 111
    invoke-direct {v0, p0}, LM6/K0$d;-><init>(LM6/K0;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p1, p2, p3, v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    invoke-virtual {p0, v0}, LM6/K0;->u2(Z)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_3
    iget p3, p0, LM6/K0;->w:I

    .line 123
    .line 124
    if-ne p3, p2, :cond_5

    .line 125
    .line 126
    iput v0, p0, LM6/K0;->w:I

    .line 127
    .line 128
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkClient()Z

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    if-eqz p2, :cond_4

    .line 133
    .line 134
    iget-object p2, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 135
    .line 136
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    :cond_4
    iget-object p2, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 140
    .line 141
    invoke-virtual {p2, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, LM6/K0;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 145
    .line 146
    const p2, 0x7f1304a9

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setText(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->deinit()V

    .line 161
    .line 162
    .line 163
    iget-object p1, p0, LM6/K0;->q:Lt5/z;

    .line 164
    .line 165
    invoke-interface {p1, v0}, Lt5/z;->startHibyLinkServer(Z)V

    .line 166
    .line 167
    .line 168
    :cond_5
    :goto_0
    return-void
.end method

.method public lazyFetchData()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K0;->q:Lt5/z;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final synthetic m2()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, LM6/K0;->r2(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    const/16 v0, 0xe56

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, LM6/K0;->q2(Z)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Landroid/content/Intent;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-class v2, Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LM6/K0;->r:Landroid/app/Activity;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput-object p1, p0, LM6/K0;->r:Landroid/app/Activity;

    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LM6/K0;->x:I

    .line 5
    .line 6
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 7
    .line 8
    if-eq v0, p1, :cond_0

    .line 9
    .line 10
    iput p1, p0, LM6/K0;->x:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p2, 0x7f0d014e

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LM6/K0;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, LM6/K0;->h2()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, LM6/K0;->i2()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LM6/K0;->g2()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, LM6/K0;->c2()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget p2, p2, Landroid/content/res/Configuration;->orientation:I

    .line 37
    .line 38
    iput p2, p0, LM6/K0;->x:I

    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {p2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iput-object p2, p0, LM6/K0;->y:Ljava/lang/String;

    .line 49
    .line 50
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/K0;->q:Lt5/z;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/z;->onDestory()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/K0;->q:Lt5/z;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, LM6/K0;->i2()V

    .line 11
    .line 12
    .line 13
    :cond_0
    if-nez p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, LM6/K0;->y:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    iput-object v0, p0, LM6/K0;->y:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v0, p0, LM6/K0;->p:Lcom/wang/avi/AVLoadingIndicatorView;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {v0, v1}, Lcom/wang/avi/AVLoadingIndicatorView;->setIndicatorColor(I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object v0, p0, LM6/K0;->g:Landroid/widget/Button;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v1, p0, LM6/K0;->g:Landroid/widget/Button;

    .line 65
    .line 66
    const v2, 0x7f08048b

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object v0, p0, LM6/K0;->q:Lt5/z;

    .line 73
    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-interface {v0, p1}, Lt5/z;->onHiddenChange(Z)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public final synthetic p2(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/K0;->l:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, LM6/K0;->l:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public final q2(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/server/JNIManager;->init(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const v0, 0x7f13065e

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->getInstance()Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, LM6/D0;

    .line 45
    .line 46
    invoke-direct {v0}, LM6/D0;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->setHeartbeatListener(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v0, Lcom/auraudio/music/smartplayer/event/ScanEvent;

    .line 57
    .line 58
    const/4 v1, 0x2

    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/event/ScanEvent;-><init>(II)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    iget-object p1, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 67
    .line 68
    const/16 v0, 0x8

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkClient()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    iget-object p1, p0, LM6/K0;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    :cond_2
    invoke-virtual {p0}, LM6/K0;->v2()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, LM6/K0;->s2()V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, LM6/K0;->q:Lt5/z;

    .line 91
    .line 92
    const/4 v0, 0x1

    .line 93
    invoke-interface {p1, v0}, Lt5/z;->startHibyLinkServer(Z)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public r0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public final r2(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K0;->h:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s2()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LM6/K0;->Z1()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBleEnable(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadHiByLinkServerBt()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v0, LM6/K0$l;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LM6/K0$l;-><init>(LM6/K0;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LM6/K0;->s:LM6/K0$l;

    .line 23
    .line 24
    const/16 v1, 0xfa

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LM6/K0$l;->b(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public t2(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K0;->E:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final u2(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, LM6/K0;->r2(Z)V

    .line 5
    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final v2()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getModelNumber()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LM6/K0;->b2()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const v4, 0x7f1304a9

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v4}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v4, "  "

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v3, " ("

    .line 56
    .line 57
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ")"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    :cond_0
    iget-object v0, p0, LM6/K0;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setText(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final w2(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/K0;->H:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LM6/K0;->H:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LM6/K0;->H:Landroid/os/Handler;

    .line 15
    .line 16
    const-wide/16 v1, 0x64

    .line 17
    .line 18
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public y0()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K0;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/K0;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LM6/K0;->v2()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
