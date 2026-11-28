.class public Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;,
        Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;

.field public c:I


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
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->c:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic E3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->E3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->c:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->A3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->F3(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A3(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ALBUM_COVER_SET"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final B3()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ALBUM_COVER_SET"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final C3()[I
    .locals 3

    .line 1
    const v0, 0x7f1302c7

    .line 2
    .line 3
    .line 4
    const v1, 0x7f1302dc

    .line 5
    .line 6
    .line 7
    const v2, 0x7f1307ce

    .line 8
    .line 9
    .line 10
    filled-new-array {v2, v0, v1}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final D3()Ljava/util/List;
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
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f1307cd

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    const v1, 0x7f1302c6

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    const v1, 0x7f1302db

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public final F3(Landroid/content/Context;I)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->D3()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/CharSequence;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0d00ca

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const v2, 0x7f0a092c

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->C3()[I

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    aget p2, v2, p2

    .line 54
    .line 55
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 63
    .line 64
    new-instance p2, LB4/q;

    .line 65
    .line 66
    invoke-direct {p2, v0}, LB4/q;-><init>(LP6/A;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, LP6/A;->show()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d005e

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
    new-instance v0, LB4/p;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LB4/p;-><init>(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;)V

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
    const v1, 0x7f13006a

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
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$a;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->B3()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->c:I

    .line 86
    .line 87
    const v1, 0x7f0a04b2

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Landroid/widget/ListView;

    .line 95
    .line 96
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->a:Landroid/widget/ListView;

    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 100
    .line 101
    .line 102
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;

    .line 103
    .line 104
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->D3()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;->b(Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->a:Landroid/widget/ListView;

    .line 117
    .line 118
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$b;

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 121
    .line 122
    .line 123
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->a:Landroid/widget/ListView;

    .line 124
    .line 125
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;

    .line 126
    .line 127
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_0

    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 144
    .line 145
    .line 146
    :cond_0
    const p1, 0x7f0a01ec

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 154
    .line 155
    .line 156
    return-void
.end method
