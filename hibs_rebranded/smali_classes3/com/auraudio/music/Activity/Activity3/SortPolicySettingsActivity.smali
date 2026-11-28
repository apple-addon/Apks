.class public Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;

.field public c:Z

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->c:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->b:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static E3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "sort_setting_first_letter"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const p1, 0x7f130651

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :cond_0
    const-string v1, "sort_setting_last_modify_DESC"

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const p1, 0x7f130653

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string v1, "sort_setting_last_modify_ASC"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    const p1, 0x7f130652

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const-string v1, "sort_setting_file_size_DESC"

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    const p1, 0x7f130650

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const-string v1, "sort_setting_file_size_ASC"

    .line 67
    .line 68
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    const p1, 0x7f13064f

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    goto :goto_0

    .line 82
    :cond_4
    const-string v1, "sort_setting_audio_length_DESC"

    .line 83
    .line 84
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_5

    .line 89
    .line 90
    const p1, 0x7f13064e

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    goto :goto_0

    .line 98
    :cond_5
    const-string v1, "sort_setting_audio_length_ASC"

    .line 99
    .line 100
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_6

    .line 105
    .line 106
    const p1, 0x7f13064d

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    goto :goto_0

    .line 114
    :cond_6
    const-string v1, "sort_setting_audio_format"

    .line 115
    .line 116
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_7

    .line 121
    .line 122
    const p1, 0x7f13064c

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    :cond_7
    :goto_0
    return-object v0
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->lambda$onCreate$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->D3()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->C3()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->c:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public final C3()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 10
    .line 11
    const-string v1, "sort_setting_first_letter"

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 17
    .line 18
    const-string v1, "sort_setting_last_modify_DESC"

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 24
    .line 25
    const-string v1, "sort_setting_last_modify_ASC"

    .line 26
    .line 27
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 31
    .line 32
    const-string v1, "sort_setting_file_size_DESC"

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 38
    .line 39
    const-string v1, "sort_setting_file_size_ASC"

    .line 40
    .line 41
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 45
    .line 46
    const-string v1, "sort_setting_audio_length_DESC"

    .line 47
    .line 48
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 52
    .line 53
    const-string v1, "sort_setting_audio_length_ASC"

    .line 54
    .line 55
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 59
    .line 60
    const-string v1, "sort_setting_audio_format"

    .line 61
    .line 62
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->d:Ljava/util/List;

    .line 66
    .line 67
    return-object v0
.end method

.method public final D3()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicySettingSave(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d003e

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, LB4/d4;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LB4/d4;-><init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a094a

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f13014c

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const v0, 0x7f0a03e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/ImageButton;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f1300fa

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, LB4/e4;

    .line 74
    .line 75
    invoke-direct {v1, p0}, LB4/e4;-><init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a04b2

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/ListView;

    .line 89
    .line 90
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->a:Landroid/widget/ListView;

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 94
    .line 95
    .line 96
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;

    .line 97
    .line 98
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->b:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->C3()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;->a(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->a:Landroid/widget/ListView;

    .line 111
    .line 112
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->b:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 115
    .line 116
    .line 117
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->a:Landroid/widget/ListView;

    .line 118
    .line 119
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;

    .line 120
    .line 121
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_0

    .line 132
    .line 133
    const/4 v1, 0x0

    .line 134
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 138
    .line 139
    .line 140
    :cond_0
    const p1, 0x7f0a01ec

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method
