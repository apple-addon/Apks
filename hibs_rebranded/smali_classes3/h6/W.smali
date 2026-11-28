.class public Lh6/W;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/W$a;
    }
.end annotation


# static fields
.field public static k:Lcom/auraudio/music/online/sony/SonyVipTypeInfo;


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Landroid/view/View;

.field public c:Z

.field public d:Landroid/widget/ListView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/RelativeLayout;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/widget/ImageView;

.field public i:Landroid/widget/CheckBox;

.field public j:Lh6/W$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 6
    const-string v0, "SonyHiResHomePage"

    iput-object v0, p0, Lh6/W;->a:Ljava/lang/String;

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lh6/W;->c:Z

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    const-string v0, "SonyHiResHomePage"

    iput-object v0, p0, Lh6/W;->a:Ljava/lang/String;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lh6/W;->c:Z

    .line 4
    sput-object p1, Lh6/W;->k:Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    return-void
.end method

.method public static synthetic A1(Lh6/W;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lh6/W;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/W;->i:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method private C1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/W;->d:Landroid/widget/ListView;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private E1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/W;->d:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private G1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "id"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string v1, "icon"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private initAdapter()V
    .locals 2

    .line 1
    new-instance v0, Lh6/W$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lh6/W$a;-><init>(Lh6/W;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lh6/W;->j:Lh6/W$a;

    .line 7
    .line 8
    iget-object v1, p0, Lh6/W;->d:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lh6/W;->d:Landroid/widget/ListView;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lh6/W;->k:Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lh6/W;->H1(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private initView(Landroid/view/View;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, 0x7f0a0606

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/widget/ListView;

    .line 10
    .line 11
    iput-object v1, p0, Lh6/W;->d:Landroid/widget/ListView;

    .line 12
    .line 13
    const v1, 0x7f0a0627

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/widget/TextView;

    .line 21
    .line 22
    iput-object v1, p0, Lh6/W;->e:Landroid/widget/TextView;

    .line 23
    .line 24
    const v1, 0x7f0a0628

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 32
    .line 33
    iput-object v1, p0, Lh6/W;->f:Landroid/widget/RelativeLayout;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lh6/W;->d:Landroid/widget/ListView;

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    const v1, 0x7f0a080b

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroid/widget/ImageView;

    .line 52
    .line 53
    iput-object v1, p0, Lh6/W;->g:Landroid/widget/ImageView;

    .line 54
    .line 55
    const v1, 0x7f0a080c

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/widget/ImageView;

    .line 63
    .line 64
    iput-object v1, p0, Lh6/W;->h:Landroid/widget/ImageView;

    .line 65
    .line 66
    sget-object v1, Lh6/W;->k:Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/SonyVipTypeInfo;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const-string v3, "Premium"

    .line 73
    .line 74
    invoke-virtual {v1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_0

    .line 79
    .line 80
    iget-object v1, p0, Lh6/W;->g:Landroid/widget/ImageView;

    .line 81
    .line 82
    const v3, 0x7f0804df

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lh6/W;->h:Landroid/widget/ImageView;

    .line 89
    .line 90
    const v3, 0x7f0804e9

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iget-object v1, p0, Lh6/W;->g:Landroid/widget/ImageView;

    .line 98
    .line 99
    const v3, 0x7f0804e0

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lh6/W;->h:Landroid/widget/ImageView;

    .line 106
    .line 107
    const v3, 0x7f0804e8

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 111
    .line 112
    .line 113
    :goto_0
    invoke-direct {p0}, Lh6/W;->initAdapter()V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const v3, 0x7f0a0508

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    check-cast v4, Landroid/widget/CheckBox;

    .line 128
    .line 129
    const v5, 0x7f0804c4

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v4, v5}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    check-cast v1, Landroid/widget/CheckBox;

    .line 140
    .line 141
    iput-object v1, p0, Lh6/W;->i:Landroid/widget/CheckBox;

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 144
    .line 145
    .line 146
    const v1, 0x7f0a097b

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Landroid/widget/TextView;

    .line 154
    .line 155
    new-instance v1, Lh6/V;

    .line 156
    .line 157
    invoke-direct {v1, p0}, Lh6/V;-><init>(Lh6/W;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-static {v1}, Lcom/auraudio/music/tools/VipTool;->getLang(Landroid/content/Context;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    const/4 v3, 0x2

    .line 172
    new-array v3, v3, [Ljava/lang/Object;

    .line 173
    .line 174
    aput-object v1, v3, v2

    .line 175
    .line 176
    const-string v1, "SonyVip2"

    .line 177
    .line 178
    aput-object v1, v3, v0

    .line 179
    .line 180
    const-string v0, "http://track.auraudio.com/Manual/Find?l=%s&p=HiByMusic%s"

    .line 181
    .line 182
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/VipTool;->initTermsOfService(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    return-void
.end method

.method private synthetic lambda$initView$0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lh6/W;->i:Landroid/widget/CheckBox;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic y1(Lh6/W;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lh6/W;->lambda$initView$0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Lh6/W;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lh6/W;->isBindMobile()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public F1(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V
    .locals 0

    .line 1
    sput-object p1, Lh6/W;->k:Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lh6/W;->H1(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H1(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/W;->j:Lh6/W$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyVipTypeInfo;->getList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lh6/W$a;->a(Lh6/W$a;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyVipTypeInfo;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "Premium"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lh6/W;->g:Landroid/widget/ImageView;

    .line 27
    .line 28
    const v1, 0x7f0804df

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Lh6/W;->h:Landroid/widget/ImageView;

    .line 39
    .line 40
    const v1, 0x7f0804e9

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, Lh6/W;->g:Landroid/widget/ImageView;

    .line 52
    .line 53
    const v1, 0x7f0804e0

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object v0, p0, Lh6/W;->h:Landroid/widget/ImageView;

    .line 64
    .line 65
    const v1, 0x7f0804e8

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    return-void
.end method

.method public final isBindMobile()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    xor-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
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
    const p3, 0x7f0d02c6

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lh6/W;->b:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lh6/W;->initView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lh6/W;->b:Landroid/view/View;

    .line 15
    .line 16
    return-object p1
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
