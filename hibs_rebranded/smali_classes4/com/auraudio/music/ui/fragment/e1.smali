.class public Lcom/auraudio/music/ui/fragment/e1;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/e1$i;,
        Lcom/auraudio/music/ui/fragment/e1$h;,
        Lcom/auraudio/music/ui/fragment/e1$e;,
        Lcom/auraudio/music/ui/fragment/e1$g;,
        Lcom/auraudio/music/ui/fragment/e1$f;,
        Lcom/auraudio/music/ui/fragment/e1$d;,
        Lcom/auraudio/music/ui/fragment/e1$j;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/LinearLayout;

.field public b:Lcom/auraudio/music/ui/widgets/UserInfoItem;

.field public c:Lcom/auraudio/music/ui/widgets/UserInfoItem;

.field public d:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

.field public e:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

.field public f:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

.field public g:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

.field public h:Lcom/auraudio/music/Activity/SettingActivity;

.field public i:Landroid/content/Intent;

.field public j:Z

.field public k:Landroid/os/Handler;

.field public l:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

.field public m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/e1;->j:Z

    .line 6
    .line 7
    new-instance v0, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e1;->k:Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/ui/fragment/e1$a;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/e1$a;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e1;->l:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/ui/fragment/e1$b;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/e1$b;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e1;->m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/e1;)Landroid/content/Intent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->i:Landroid/content/Intent;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/e1;Landroid/content/Intent;)Landroid/content/Intent;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->i:Landroid/content/Intent;

    .line 2
    .line 3
    return-object p1
.end method

.method private G1()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->FILTER_NOSONG_FILE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e1;->m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 14
    .line 15
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->NO_SCAN_SIZE_500K:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e1;->m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 21
    .line 22
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 23
    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->NO_SCAN_LENGTH_60S:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e1;->m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 28
    .line 29
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->CREATE_M3U_PLAYLIST:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e1;->m:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 35
    .line 36
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public static synthetic s1(Lcom/auraudio/music/ui/fragment/e1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/e1;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/e1;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/e1;->j:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/Activity/SettingActivity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->h:Lcom/auraudio/music/Activity/SettingActivity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->l:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/e1;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->k:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e1;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public H1(Lcom/auraudio/music/Activity/SettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->h:Lcom/auraudio/music/Activity/SettingActivity;

    .line 2
    .line 3
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d026b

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
    check-cast p1, Landroid/widget/LinearLayout;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const p2, 0x7f0a0760

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem;->c()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 28
    .line 29
    new-instance p2, Lcom/auraudio/music/ui/fragment/e1$i;

    .line 30
    .line 31
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/e1$i;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 38
    .line 39
    const p2, 0x7f0a0761

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem;->c()V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem;

    .line 54
    .line 55
    new-instance p2, Lcom/auraudio/music/ui/fragment/e1$h;

    .line 56
    .line 57
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/e1$h;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 64
    .line 65
    const p2, 0x7f0a0763

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 73
    .line 74
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance p2, Lcom/auraudio/music/ui/fragment/e1$e;

    .line 81
    .line 82
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/e1$e;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 89
    .line 90
    const p2, 0x7f0a05d5

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 98
    .line 99
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance p2, Lcom/auraudio/music/ui/fragment/e1$g;

    .line 106
    .line 107
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/e1$g;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 114
    .line 115
    const p2, 0x7f0a05d4

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 123
    .line 124
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance p2, Lcom/auraudio/music/ui/fragment/e1$f;

    .line 131
    .line 132
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/e1$f;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 139
    .line 140
    const p2, 0x7f0a021d

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 148
    .line 149
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 150
    .line 151
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    new-instance p2, Lcom/auraudio/music/ui/fragment/e1$d;

    .line 156
    .line 157
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/e1$d;-><init>(Lcom/auraudio/music/ui/fragment/e1;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 161
    .line 162
    .line 163
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e1;->G1()V

    .line 164
    .line 165
    .line 166
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1;->a:Landroid/widget/LinearLayout;

    .line 167
    .line 168
    return-object p1
.end method
