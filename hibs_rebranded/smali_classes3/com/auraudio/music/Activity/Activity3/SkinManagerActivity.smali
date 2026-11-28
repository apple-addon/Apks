.class public Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;
    }
.end annotation


# static fields
.field public static final o:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/auraudio/music/ui/view/ThemeSelectView;

.field public e:Lcom/auraudio/music/ui/view/ThemeSelectView;

.field public f:Lcom/auraudio/music/ui/view/ThemeSelectView;

.field public g:Lcom/auraudio/music/ui/view/ThemeSelectView;

.field public h:Lcom/auraudio/music/ui/view/ThemeSelectView;

.field public i:Ljava/lang/String;

.field public j:Landroid/widget/Button;

.field public k:[I

.field public l:[I

.field public m:Landroid/widget/ImageView;

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->o:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 7
    .line 8
    const/16 v0, 0xc

    .line 9
    .line 10
    new-array v1, v0, [I

    .line 11
    .line 12
    fill-array-data v1, :array_0

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->k:[I

    .line 16
    .line 17
    new-array v0, v0, [I

    .line 18
    .line 19
    fill-array-data v0, :array_1

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->l:[I

    .line 23
    .line 24
    const/4 v0, -0x1

    .line 25
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->n:I

    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :array_0
    .array-data 4
        0x7f080166
        0x7f080167
        0x7f080168
        0x7f080169
        0x7f08016a
        0x7f08016b
        0x7f08016c
        0x7f08016d
        0x7f08016e
        0x7f08016f
        0x7f080170
        0x7f080171
    .end array-data

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    :array_1
    .array-data 4
        0x7f08050f
        0x7f080510
        0x7f080511
        0x7f080512
        0x7f080513
        0x7f080514
        0x7f080515
        0x7f080516
        0x7f080517
        0x7f080518
        0x7f080519
        0x7f08051a
    .end array-data
.end method

.method private A3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;

    .line 8
    .line 9
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->b:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private initUI()V
    .locals 2

    .line 1
    const v0, 0x7f0a094a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f130615

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a03e9

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/ImageButton;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 31
    .line 32
    .line 33
    const v1, 0x7f1300fa

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, LB4/J3;

    .line 44
    .line 45
    invoke-direct {v1, p0}, LB4/J3;-><init>(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    const v0, 0x7f0a088d

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/ImageView;

    .line 59
    .line 60
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->m:Landroid/widget/ImageView;

    .line 61
    .line 62
    const v0, 0x7f0a023e

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 70
    .line 71
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->d:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 72
    .line 73
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    const v0, 0x7f0a0390

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->e:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f0a00ec

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->f:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 100
    .line 101
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    const v0, 0x7f0a0229

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 112
    .line 113
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->g:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 114
    .line 115
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    const v0, 0x7f0a015d

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Landroid/widget/Button;

    .line 126
    .line 127
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->j:Landroid/widget/Button;

    .line 128
    .line 129
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 130
    .line 131
    .line 132
    const v0, 0x7f0a0226

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 140
    .line 141
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 142
    .line 143
    const v0, 0x7f0a055e

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 151
    .line 152
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 153
    .line 154
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->K()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_0

    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 161
    .line 162
    const/4 v1, 0x0

    .line 163
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 167
    .line 168
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 169
    .line 170
    .line 171
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->A3()V

    .line 172
    .line 173
    .line 174
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->B3()V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method private synthetic lambda$initUI$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->k:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->n:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->n:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->B3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B3()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->d:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->e:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->f:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->g:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->m:Landroid/widget/ImageView;

    .line 43
    .line 44
    const v3, 0x7f08051e

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 53
    .line 54
    const-string v3, "green"

    .line 55
    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->d:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->e:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->f:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->g:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->m:Landroid/widget/ImageView;

    .line 88
    .line 89
    const v3, 0x7f08051c

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 98
    .line 99
    const-string v3, "black"

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_2

    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->d:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 108
    .line 109
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->e:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->f:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->g:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 128
    .line 129
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->m:Landroid/widget/ImageView;

    .line 133
    .line 134
    const v3, 0x7f08051b

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 138
    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 143
    .line 144
    const-string v3, "miku"

    .line 145
    .line 146
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_3

    .line 151
    .line 152
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->d:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->e:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 158
    .line 159
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->f:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 163
    .line 164
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->g:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 168
    .line 169
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 175
    .line 176
    .line 177
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->m:Landroid/widget/ImageView;

    .line 178
    .line 179
    const v3, 0x7f08051d

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 183
    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 187
    .line 188
    const-string v3, "custom"

    .line 189
    .line 190
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_6

    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->d:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 197
    .line 198
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->e:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 202
    .line 203
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->f:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 207
    .line 208
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->g:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->h:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 217
    .line 218
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 222
    .line 223
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 227
    .line 228
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_5

    .line 233
    .line 234
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    const/4 v3, 0x6

    .line 241
    if-le v0, v3, :cond_5

    .line 242
    .line 243
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->l:[I

    .line 254
    .line 255
    array-length v4, v3

    .line 256
    if-ge v0, v4, :cond_4

    .line 257
    .line 258
    if-ltz v0, :cond_4

    .line 259
    .line 260
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->m:Landroid/widget/ImageView;

    .line 261
    .line 262
    aget v3, v3, v0

    .line 263
    .line 264
    invoke-virtual {v4, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 265
    .line 266
    .line 267
    :cond_4
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->n:I

    .line 268
    .line 269
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 270
    .line 271
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 272
    .line 273
    .line 274
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->b:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;

    .line 275
    .line 276
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 277
    .line 278
    .line 279
    :cond_6
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->j:Landroid/widget/Button;

    .line 288
    .line 289
    const v5, 0x7f08048b

    .line 290
    .line 291
    .line 292
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 293
    .line 294
    .line 295
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 296
    .line 297
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    if-eqz v3, :cond_7

    .line 302
    .line 303
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    .line 306
    move-result v3

    .line 307
    if-nez v3, :cond_8

    .line 308
    .line 309
    :cond_7
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_9

    .line 316
    .line 317
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->j:Landroid/widget/Button;

    .line 318
    .line 319
    const v1, 0x7f1306bf

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 323
    .line 324
    .line 325
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->j:Landroid/widget/Button;

    .line 326
    .line 327
    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 328
    .line 329
    .line 330
    goto :goto_1

    .line 331
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->j:Landroid/widget/Button;

    .line 332
    .line 333
    const v2, 0x7f1306c0

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 337
    .line 338
    .line 339
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->j:Landroid/widget/Button;

    .line 340
    .line 341
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 342
    .line 343
    .line 344
    :goto_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x4

    .line 7
    sparse-switch p1, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto/16 :goto_1

    .line 11
    .line 12
    :sswitch_0
    const-string p1, "miku"

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :sswitch_1
    const-string p1, "green"

    .line 24
    .line 25
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :sswitch_2
    const-string p1, ""

    .line 34
    .line 35
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :sswitch_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 54
    .line 55
    const-string v1, "custom"

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    const-string p1, "custom0"

    .line 71
    .line 72
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 73
    .line 74
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {p0, p1}, Lcom/auraudio/music/skinloader/a;->x0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_2

    .line 87
    .line 88
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/StatusBarUtil;->setStatusTextColor(ZLandroid/app/Activity;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    invoke-static {p0, p1, v0, v0}, Lcom/auraudio/music/tools/Util;->translucentStatusbar(Landroid/app/Activity;ZZZ)Z

    .line 100
    .line 101
    .line 102
    const p1, 0x7f130616

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    const p1, 0x7f13035e

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :sswitch_5
    const-string p1, "black"

    .line 125
    .line 126
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->i:Ljava/lang/String;

    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 129
    .line 130
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->B3()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :sswitch_data_0
    .sparse-switch
        0x7f0a00ec -> :sswitch_5
        0x7f0a015d -> :sswitch_4
        0x7f0a0229 -> :sswitch_3
        0x7f0a023e -> :sswitch_2
        0x7f0a0390 -> :sswitch_1
        0x7f0a055e -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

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
    const p1, 0x7f0d005f

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->initUI()V

    .line 20
    .line 21
    .line 22
    const p1, 0x7f0a01ec

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
