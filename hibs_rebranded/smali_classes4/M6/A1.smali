.class public LM6/A1;
.super LM6/y;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/A1$e;
    }
.end annotation


# static fields
.field public static final g:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public c:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public d:LM6/A1$e;

.field public e:Lt5/I;

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LM6/A1;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LM6/A1;->g:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A1()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, LM6/A1;->g:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private B1()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/LanguageTool;->getAppLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "Default"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-string v2, "CN"

    .line 16
    .line 17
    const-string v3, "HK"

    .line 18
    .line 19
    const-string v4, "EN"

    .line 20
    .line 21
    if-eqz v1, :cond_5

    .line 22
    .line 23
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v1, 0x18

    .line 26
    .line 27
    if-lt v0, v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Landroidx/appcompat/app/i;->a(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static {v0, v1}, LY/t;->a(Landroid/os/LocaleList;I)Ljava/util/Locale;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 64
    .line 65
    :goto_0
    invoke-virtual {v0}, Ljava/util/Locale;->getDisplayName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const-string v5, "\u7b80\u4f53"

    .line 70
    .line 71
    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-nez v5, :cond_4

    .line 76
    .line 77
    const-string v5, "\u4e2d\u56fd"

    .line 78
    .line 79
    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_1

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_1
    const-string v2, "\u7e41\u9ad4"

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-string v2, "zh_TW"

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_3

    .line 105
    .line 106
    const-string v0, "\u53f0\u7063"

    .line 107
    .line 108
    invoke-virtual {v1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_2

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    return-object v4

    .line 116
    :cond_3
    :goto_1
    return-object v3

    .line 117
    :cond_4
    :goto_2
    return-object v2

    .line 118
    :cond_5
    const-string v1, "Simplified"

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_6

    .line 125
    .line 126
    return-object v2

    .line 127
    :cond_6
    const-string v1, "Traditional"

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_7

    .line 134
    .line 135
    return-object v3

    .line 136
    :cond_7
    return-object v4
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0573

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    iput-object v0, p0, LM6/A1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 13
    .line 14
    const v1, 0x7f080297

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a0572

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/widget/ListView;

    .line 28
    .line 29
    iput-object p1, p0, LM6/A1;->a:Landroid/widget/ListView;

    .line 30
    .line 31
    iget-object p1, p0, LM6/A1;->d:LM6/A1$e;

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    new-instance p1, LM6/A1$e;

    .line 36
    .line 37
    invoke-direct {p1, p0}, LM6/A1$e;-><init>(LM6/A1;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LM6/A1;->d:LM6/A1$e;

    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, LM6/A1;->a:Landroid/widget/ListView;

    .line 43
    .line 44
    iget-object v0, p0, LM6/A1;->d:LM6/A1$e;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LM6/A1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 50
    .line 51
    new-instance v0, LM6/A1$a;

    .line 52
    .line 53
    invoke-direct {v0, p0}, LM6/A1$a;-><init>(LM6/A1;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LM6/A1;->a:Landroid/widget/ListView;

    .line 60
    .line 61
    new-instance v0, LM6/A1$b;

    .line 62
    .line 63
    invoke-direct {v0, p0}, LM6/A1$b;-><init>(LM6/A1;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-direct {p0}, LM6/A1;->B1()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, LM6/A1$c;

    .line 78
    .line 79
    invoke-direct {v1, p0}, LM6/A1$c;-><init>(LM6/A1;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->updateMmqExplain(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static synthetic t1(LM6/A1;)Lt5/I;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/A1;->e:Lt5/I;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(LM6/A1;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/A1;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private updateDatas()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM6/A1$d;

    .line 6
    .line 7
    invoke-direct {v1, p0}, LM6/A1$d;-><init>(LM6/A1;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->getSupportDevice(ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic w1(LM6/A1;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/A1;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x1(LM6/A1;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/A1;->E1(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/A1;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/A1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(LM6/A1;)LM6/A1$e;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/A1;->d:LM6/A1$e;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public C1(Lt5/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/A1;->e:Lt5/I;

    .line 2
    .line 3
    return-void
.end method

.method public final E1(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "android.intent.action.VIEW"

    .line 8
    .line 9
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v1, 0x7f130041

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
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

    .line 1
    const p3, 0x7f0d0159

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
    invoke-direct {p0, p1}, LM6/A1;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/A1;->updateDatas()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
