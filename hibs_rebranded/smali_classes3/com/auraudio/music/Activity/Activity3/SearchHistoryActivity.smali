.class public Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/T$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Landroid/widget/Button;

.field public c:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;

.field public d:Landroid/widget/EditText;

.field public e:Landroid/widget/ImageButton;

.field public f:Lcom/auraudio/music/widget/m;

.field public g:Lt5/T;

.field public h:Landroid/view/View;

.field public i:Landroid/widget/ImageButton;

.field public j:Landroid/widget/ImageButton;

.field public k:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->k:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->G3(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->I3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)Lt5/T;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 2
    .line 3
    return-object p0
.end method

.method private E3()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->c:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->a:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v1, LB4/x3;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LB4/x3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private synthetic H3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/T;->onClickSearchButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic I3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->toggleInputMethod()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic L3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->f:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01c8

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->f:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/16 v2, 0x8

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const v0, 0x7f0a01f0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v2, 0x0

    .line 54
    :goto_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
.end method

.method private initFoucsMove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->i:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->e:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->b:Landroid/widget/Button;

    .line 18
    .line 19
    const v1, 0x7f08010a

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->j:Landroid/widget/ImageButton;

    .line 26
    .line 27
    const v1, 0x7f08044f

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 34
    .line 35
    const v1, 0x7f080484

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    new-instance v1, LB4/y3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LB4/y3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 12
    .line 13
    new-instance v1, LB4/z3;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LB4/z3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$b;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->b:Landroid/widget/Button;

    .line 42
    .line 43
    new-instance v1, LB4/A3;

    .line 44
    .line 45
    invoke-direct {v1, p0}, LB4/A3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 52
    .line 53
    new-instance v1, LB4/B3;

    .line 54
    .line 55
    invoke-direct {v1, p0}, LB4/B3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private initUI()V
    .locals 4

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, LB4/C3;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/C3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a03e9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ImageButton;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->i:Landroid/widget/ImageButton;

    .line 28
    .line 29
    new-instance v1, LB4/D3;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LB4/D3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a03eb

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/ImageButton;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->j:Landroid/widget/ImageButton;

    .line 47
    .line 48
    new-instance v1, LB4/E3;

    .line 49
    .line 50
    invoke-direct {v1, p0}, LB4/E3;-><init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    const v0, 0x7f0a04b2

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/ListView;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->a:Landroid/widget/ListView;

    .line 66
    .line 67
    const v0, 0x7f0a0119

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/widget/Button;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->b:Landroid/widget/Button;

    .line 77
    .line 78
    const v0, 0x7f0a02ce

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Landroid/widget/EditText;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 88
    .line 89
    const v0, 0x7f0a03ed

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroid/widget/ImageButton;

    .line 97
    .line 98
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->e:Landroid/widget/ImageButton;

    .line 99
    .line 100
    const v0, 0x7f0a01f9

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->b:Landroid/widget/Button;

    .line 114
    .line 115
    const/4 v2, 0x1

    .line 116
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const-string v1, "extra_search_type"

    .line 124
    .line 125
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    const/4 v1, 0x6

    .line 130
    const/4 v2, 0x0

    .line 131
    if-ne v0, v1, :cond_0

    .line 132
    .line 133
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 134
    .line 135
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_0
    const/4 v1, 0x2

    .line 140
    if-ne v0, v1, :cond_1

    .line 141
    .line 142
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 145
    .line 146
    .line 147
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 148
    .line 149
    const v2, 0x7f0a0187

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    check-cast v1, Landroid/widget/TextView;

    .line 157
    .line 158
    const-string v2, "Genres"

    .line 159
    .line 160
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 161
    .line 162
    .line 163
    const v1, 0x7f1305df

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    const v2, 0x7f130692

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    const v3, 0x7f130633

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 189
    .line 190
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 195
    .line 196
    const/16 v2, 0x8

    .line 197
    .line 198
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 199
    .line 200
    .line 201
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->h:Landroid/view/View;

    .line 202
    .line 203
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->f:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->f:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->H3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->K3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->L3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->J3(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final F3()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/T;->setView(Lt5/T$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic G3(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 2
    .line 3
    invoke-interface {p1, p2, p3}, Lt5/T;->onItemClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic J3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/T;->onClickSearchHistoryCleanButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic K3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-interface {v0, p1}, Lt5/T;->onClickSingerClassifyButton(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->c:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$c;->a(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public cleanSearchEditText()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getSearchString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0d0059

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const p1, 0x7f0d0058

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->initUI()V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->initListener()V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->E3()V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->initBottomPlayBar()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->F3()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->initFoucsMove()V

    .line 45
    .line 46
    .line 47
    :cond_1
    const p1, 0x7f0a09e9

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/T;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->removeBottomPlayBar()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->g:Lt5/T;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/T;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final toggleInputMethod()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 4
    .line 5
    .line 6
    const-string v0, "input_method"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 13
    .line 14
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->k:Z

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 26
    .line 27
    .line 28
    iput-boolean v2, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->k:Z

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->d:Landroid/widget/EditText;

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->k:Z

    .line 38
    .line 39
    :goto_0
    return-void
.end method
