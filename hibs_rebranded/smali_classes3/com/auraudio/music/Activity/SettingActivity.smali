.class public Lcom/auraudio/music/Activity/SettingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/t0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/SettingActivity$d;
    }
.end annotation


# static fields
.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = 0x3

.field public static final l:Ljava/lang/String; = "type"


# instance fields
.field public a:I

.field public b:Landroid/widget/FrameLayout;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/ImageButton;

.field public e:Lcom/auraudio/music/tools/MyGestureDetector;

.field public f:LM6/L0;

.field public g:Lcom/auraudio/music/Activity/SettingActivity$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->a:I

    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->a:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x2

    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/SettingActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SettingActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/SettingActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/SettingActivity;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/SettingActivity;)LM6/L0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SettingActivity;->f:LM6/L0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/SettingActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SettingActivity;->C3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private z3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->d:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A3()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/SettingActivity$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Activity/SettingActivity$d;-><init>(Lcom/auraudio/music/Activity/SettingActivity;Lcom/auraudio/music/Activity/SettingActivity$a;)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->g:Lcom/auraudio/music/Activity/SettingActivity$d;

    .line 8
    .line 9
    new-instance v0, Landroid/content/IntentFilter;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "com.auraudio.music.Activity.SettingActivity.HibyLink_DisConnect_Filter"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Activity/SettingActivity;->g:Lcom/auraudio/music/Activity/SettingActivity$d;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final B3(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->b:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f1305fe

    .line 7
    .line 8
    .line 9
    const v1, 0x7f0a071e

    .line 10
    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v2, Lcom/auraudio/music/ui/fragment/H;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/auraudio/music/ui/fragment/H;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1, v2}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroidx/fragment/app/D;->q()I

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->c:Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :cond_0
    const/4 v2, 0x1

    .line 46
    if-ne p1, v2, :cond_1

    .line 47
    .line 48
    new-instance p1, Lcom/auraudio/music/ui/fragment/e1;

    .line 49
    .line 50
    invoke-direct {p1}, Lcom/auraudio/music/ui/fragment/e1;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p0}, Lcom/auraudio/music/ui/fragment/e1;->H1(Lcom/auraudio/music/Activity/SettingActivity;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Landroidx/fragment/app/D;->q()I

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->c:Landroid/widget/TextView;

    .line 72
    .line 73
    const v0, 0x7f1302c2

    .line 74
    .line 75
    .line 76
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    const/4 v2, 0x2

    .line 85
    if-ne p1, v2, :cond_2

    .line 86
    .line 87
    new-instance p1, Lcom/auraudio/music/ui/fragment/b1;

    .line 88
    .line 89
    invoke-direct {p1}, Lcom/auraudio/music/ui/fragment/b1;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Landroidx/fragment/app/D;->q()I

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->c:Landroid/widget/TextView;

    .line 108
    .line 109
    const v0, 0x7f13053c

    .line 110
    .line 111
    .line 112
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_2
    const/4 v2, 0x3

    .line 121
    if-ne p1, v2, :cond_4

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SettingActivity;->A3()V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->f:LM6/L0;

    .line 127
    .line 128
    if-nez p1, :cond_3

    .line 129
    .line 130
    new-instance p1, LM6/L0;

    .line 131
    .line 132
    invoke-direct {p1}, LM6/L0;-><init>()V

    .line 133
    .line 134
    .line 135
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->f:LM6/L0;

    .line 136
    .line 137
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->f:LM6/L0;

    .line 138
    .line 139
    invoke-virtual {p1, p0}, LM6/L0;->e2(Lt5/t0;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iget-object v2, p0, Lcom/auraudio/music/Activity/SettingActivity;->f:LM6/L0;

    .line 151
    .line 152
    invoke-virtual {p1, v1, v2}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Landroidx/fragment/app/D;->q()I

    .line 157
    .line 158
    .line 159
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->c:Landroid/widget/TextView;

    .line 160
    .line 161
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    :cond_4
    :goto_0
    return-void
.end method

.method public final C3()V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const v1, 0x7f0d0206

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {p0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const v2, 0x7f0a0947

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/TextView;

    .line 27
    .line 28
    new-instance v3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    const v5, 0x7f130302

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v4, ","

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    const v5, 0x7f13030c

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 77
    .line 78
    const/4 v2, 0x4

    .line 79
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 80
    .line 81
    .line 82
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 83
    .line 84
    const v2, 0x7f13025e

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 88
    .line 89
    .line 90
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 91
    .line 92
    const v2, 0x7f1300ec

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 96
    .line 97
    .line 98
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 99
    .line 100
    new-instance v2, Lcom/auraudio/music/Activity/SettingActivity$b;

    .line 101
    .line 102
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/SettingActivity$b;-><init>(Lcom/auraudio/music/Activity/SettingActivity;LP6/A;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 109
    .line 110
    new-instance v2, Lcom/auraudio/music/Activity/SettingActivity$c;

    .line 111
    .line 112
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/SettingActivity$c;-><init>(Lcom/auraudio/music/Activity/SettingActivity;LP6/A;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, LP6/A;->show()V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const v0, 0x7f0603c6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d0266

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    const p1, 0x7f0a07d2

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/Activity/e3;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/e3;-><init>(Lcom/auraudio/music/Activity/SettingActivity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 34
    .line 35
    .line 36
    const p1, 0x7f0a094a

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroid/widget/TextView;

    .line 44
    .line 45
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->c:Landroid/widget/TextView;

    .line 46
    .line 47
    const p1, 0x7f0a03e9

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Landroid/widget/ImageButton;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->d:Landroid/widget/ImageButton;

    .line 57
    .line 58
    new-instance v0, Lcom/auraudio/music/Activity/SettingActivity$a;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SettingActivity$a;-><init>(Lcom/auraudio/music/Activity/SettingActivity;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    const p1, 0x7f0a071e

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Landroid/widget/FrameLayout;

    .line 74
    .line 75
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->b:Landroid/widget/FrameLayout;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string v0, "type"

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iput p1, p0, Lcom/auraudio/music/Activity/SettingActivity;->a:I

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SettingActivity;->B3(I)V

    .line 91
    .line 92
    .line 93
    new-instance p1, Landroid/content/Intent;

    .line 94
    .line 95
    const-class v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 96
    .line 97
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 98
    .line 99
    .line 100
    new-instance v0, Lcom/auraudio/music/tools/MyGestureDetector;

    .line 101
    .line 102
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 103
    .line 104
    const/4 v2, 0x0

    .line 105
    invoke-direct {v0, p0, v2, p1, v1}, Lcom/auraudio/music/tools/MyGestureDetector;-><init>(Landroid/app/Activity;Landroid/content/Intent;Landroid/content/Intent;Ljava/lang/Boolean;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->e:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_0

    .line 115
    .line 116
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SettingActivity;->z3()V

    .line 117
    .line 118
    .line 119
    :cond_0
    const p1, 0x7f0a039f

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SettingActivity;->y3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->e:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MyGestureDetector;->getDetector()Landroid/view/GestureDetector;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public s0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final y3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->g:Lcom/auraudio/music/Activity/SettingActivity$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/Activity/SettingActivity;->a:I

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/SettingActivity;->g:Lcom/auraudio/music/Activity/SettingActivity$d;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
