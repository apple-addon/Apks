.class public Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/U$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;
    }
.end annotation


# static fields
.field public static final Y:Ljava/lang/String; = "SonySearchActivity"

.field public static final Z:I = 0x0

.field public static final b1:I = 0x2

.field public static final g1:I = 0x3

.field public static final k0:I = 0x1


# instance fields
.field public C:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

.field public D:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

.field public E:Ljava/lang/String;

.field public H:Ljava/lang/String;

.field public I:Ljava/lang/String;

.field public K:Ljava/lang/String;

.field public L:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;",
            ">;"
        }
    .end annotation
.end field

.field public M:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;",
            ">;"
        }
    .end annotation
.end field

.field public O:Z

.field public Q:Landroid/widget/RelativeLayout;

.field public T:Landroid/os/Handler;

.field public X:Lcom/auraudio/music/ui/widgets/MenuItemView;

.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

.field public c:I

.field public d:Landroid/widget/LinearLayout;

.field public e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public g:Lcom/auraudio/music/ui/adapters3/v;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lh6/P;

.field public j:Landroid/widget/ImageButton;

.field public k:Landroid/widget/ImageButton;

.field public l:Landroid/widget/EditText;

.field public m:Lcom/auraudio/music/widget/m;

.field public n:Landroid/widget/ImageButton;

.field public o:Lcom/auraudio/music/ui/widgets/MenuItemView;

.field public p:Z

.field public q:I

.field public r:I

.field public s:Landroidx/drawerlayout/widget/DrawerLayout;

.field public t:Landroid/widget/LinearLayout;

.field public u:Landroid/widget/GridView;

.field public v:Landroid/widget/GridView;

.field public w:Landroid/widget/GridView;

.field public x:Landroid/widget/GridView;

.field public y:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

.field public z:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->h:Ljava/util/List;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->p:Z

    .line 27
    .line 28
    const-string v1, ""

    .line 29
    .line 30
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->E:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->H:Ljava/lang/String;

    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->I:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->K:Ljava/lang/String;

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->O:Z

    .line 39
    .line 40
    new-instance v0, Landroid/os/Handler;

    .line 41
    .line 42
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$a;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->T:Landroid/os/Handler;

    .line 51
    .line 52
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/ui/widgets/ChildViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->L:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->L:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lh6/P;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/ui/adapters3/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 2
    .line 3
    return-object p0
.end method

.method private K3()I
    .locals 1

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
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

.method private O3()V
    .locals 9

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->getDeviceWightForCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 6
    .line 7
    const v0, 0x7f0a028d

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->s:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 17
    .line 18
    const v0, 0x7f0a028c

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->t:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    const v0, 0x7f0a028b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/Button;

    .line 37
    .line 38
    const v1, 0x7f0a028a

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroid/widget/Button;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const/4 v3, 0x1

    .line 55
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    const v0, 0x7f0a06b2

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/GridView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->u:Landroid/widget/GridView;

    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M:Ljava/util/List;

    .line 80
    .line 81
    if-nez v0, :cond_0

    .line 82
    .line 83
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M:Ljava/util/List;

    .line 89
    .line 90
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v1, 0x7f03000d

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M:Ljava/util/List;

    .line 102
    .line 103
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 104
    .line 105
    const-string v4, "0"

    .line 106
    .line 107
    const-string v5, "\u5168\u90e8"

    .line 108
    .line 109
    invoke-direct {v2, p0, v4, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M:Ljava/util/List;

    .line 116
    .line 117
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 118
    .line 119
    aget-object v3, v0, v3

    .line 120
    .line 121
    const-string v4, "200"

    .line 122
    .line 123
    invoke-direct {v2, p0, v4, v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M:Ljava/util/List;

    .line 130
    .line 131
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 132
    .line 133
    const/4 v3, 0x2

    .line 134
    aget-object v0, v0, v3

    .line 135
    .line 136
    const-string v3, "300"

    .line 137
    .line 138
    invoke-direct {v2, p0, v3, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 145
    .line 146
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 147
    .line 148
    .line 149
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 150
    .line 151
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M:Ljava/util/List;

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->c(Ljava/util/List;)V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->u:Landroid/widget/GridView;

    .line 157
    .line 158
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->u:Landroid/widget/GridView;

    .line 164
    .line 165
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->u:Landroid/widget/GridView;

    .line 171
    .line 172
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$b;

    .line 173
    .line 174
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 178
    .line 179
    .line 180
    const v0, 0x7f0a0099

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Landroid/widget/GridView;

    .line 188
    .line 189
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->v:Landroid/widget/GridView;

    .line 190
    .line 191
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 192
    .line 193
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 194
    .line 195
    .line 196
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 197
    .line 198
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->v:Landroid/widget/GridView;

    .line 199
    .line 200
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 201
    .line 202
    .line 203
    new-instance v0, Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 206
    .line 207
    .line 208
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->L:Ljava/util/List;

    .line 209
    .line 210
    new-instance v0, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    const v2, 0x7f030007

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 228
    .line 229
    .line 230
    new-instance v1, Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    const v3, 0x7f030008

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 248
    .line 249
    .line 250
    const/4 v2, 0x0

    .line 251
    const/4 v3, 0x0

    .line 252
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-ge v3, v4, :cond_1

    .line 257
    .line 258
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->L:Ljava/util/List;

    .line 259
    .line 260
    new-instance v6, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 261
    .line 262
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    check-cast v7, Ljava/lang/String;

    .line 267
    .line 268
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    check-cast v8, Ljava/lang/String;

    .line 273
    .line 274
    invoke-direct {v6, p0, v7, v8}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    add-int/lit8 v3, v3, 0x1

    .line 281
    .line 282
    goto :goto_0

    .line 283
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->v:Landroid/widget/GridView;

    .line 284
    .line 285
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 288
    .line 289
    .line 290
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 291
    .line 292
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->L:Ljava/util/List;

    .line 293
    .line 294
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->c(Ljava/util/List;)V

    .line 295
    .line 296
    .line 297
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->v:Landroid/widget/GridView;

    .line 298
    .line 299
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$c;

    .line 300
    .line 301
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 305
    .line 306
    .line 307
    const v0, 0x7f0a06e0

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    check-cast v0, Landroid/widget/GridView;

    .line 315
    .line 316
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->w:Landroid/widget/GridView;

    .line 317
    .line 318
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 319
    .line 320
    .line 321
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 322
    .line 323
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 324
    .line 325
    .line 326
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 327
    .line 328
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->w:Landroid/widget/GridView;

    .line 329
    .line 330
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 331
    .line 332
    .line 333
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->w:Landroid/widget/GridView;

    .line 334
    .line 335
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 336
    .line 337
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 338
    .line 339
    .line 340
    new-instance v0, Ljava/util/ArrayList;

    .line 341
    .line 342
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    const v3, 0x7f030009

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 358
    .line 359
    .line 360
    new-instance v1, Ljava/util/ArrayList;

    .line 361
    .line 362
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    const v4, 0x7f03000a

    .line 367
    .line 368
    .line 369
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 378
    .line 379
    .line 380
    new-instance v3, Ljava/util/ArrayList;

    .line 381
    .line 382
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 383
    .line 384
    .line 385
    const/4 v4, 0x0

    .line 386
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 387
    .line 388
    .line 389
    move-result v6

    .line 390
    if-ge v4, v6, :cond_2

    .line 391
    .line 392
    new-instance v6, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 393
    .line 394
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v7

    .line 398
    check-cast v7, Ljava/lang/String;

    .line 399
    .line 400
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    check-cast v8, Ljava/lang/String;

    .line 405
    .line 406
    invoke-direct {v6, p0, v7, v8}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    add-int/lit8 v4, v4, 0x1

    .line 413
    .line 414
    goto :goto_1

    .line 415
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 416
    .line 417
    invoke-virtual {v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->c(Ljava/util/List;)V

    .line 418
    .line 419
    .line 420
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->w:Landroid/widget/GridView;

    .line 421
    .line 422
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$d;

    .line 423
    .line 424
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 428
    .line 429
    .line 430
    const v0, 0x7f0a0378

    .line 431
    .line 432
    .line 433
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    check-cast v0, Landroid/widget/GridView;

    .line 438
    .line 439
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->x:Landroid/widget/GridView;

    .line 440
    .line 441
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 442
    .line 443
    .line 444
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 445
    .line 446
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 447
    .line 448
    .line 449
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 450
    .line 451
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->x:Landroid/widget/GridView;

    .line 452
    .line 453
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 454
    .line 455
    .line 456
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->x:Landroid/widget/GridView;

    .line 457
    .line 458
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 459
    .line 460
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 461
    .line 462
    .line 463
    new-instance v0, Ljava/util/ArrayList;

    .line 464
    .line 465
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 466
    .line 467
    .line 468
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 469
    .line 470
    const-string v2, ""

    .line 471
    .line 472
    invoke-direct {v1, p0, v2, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;

    .line 479
    .line 480
    const-string v2, "FLAC"

    .line 481
    .line 482
    invoke-direct {v1, p0, v2, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 489
    .line 490
    invoke-virtual {v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->c(Ljava/util/List;)V

    .line 491
    .line 492
    .line 493
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->x:Landroid/widget/GridView;

    .line 494
    .line 495
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$e;

    .line 496
    .line 497
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 501
    .line 502
    .line 503
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->Q3()V

    .line 504
    .line 505
    .line 506
    return-void
.end method

.method private P3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$f;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "top"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumCategoryList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private Q3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->t:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->getDeviceWightForCount()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->K3()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    mul-int/lit8 v1, v1, 0x8

    .line 18
    .line 19
    div-int/lit8 v1, v1, 0xa

    .line 20
    .line 21
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->t:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->u:Landroid/widget/GridView;

    .line 29
    .line 30
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->v:Landroid/widget/GridView;

    .line 36
    .line 37
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->w:Landroid/widget/GridView;

    .line 43
    .line 44
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->x:Landroid/widget/GridView;

    .line 50
    .line 51
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->r:I

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private SetFoucsMoveanditemMove(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$g;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$h;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters3/v;->d(Lcom/auraudio/music/ui/adapters3/v$a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private getDeviceWightForCount()I
    .locals 2

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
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
    div-int/lit16 v0, v0, 0x1f4

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    :cond_0
    return v0
.end method

.method private hideInputMethod(Landroid/view/inputmethod/InputMethodManager;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 14
    .line 15
    .line 16
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->O:Z

    .line 17
    .line 18
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01f0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->Q:Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initButtonListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->j:Landroid/widget/ImageButton;

    .line 2
    .line 3
    new-instance v1, Lh6/L;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lh6/L;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->k:Landroid/widget/ImageButton;

    .line 12
    .line 13
    new-instance v1, Lh6/M;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lh6/M;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 22
    .line 23
    new-instance v1, Lh6/N;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lh6/N;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$j;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private initFoucsMove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->n:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->j:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->k:Landroid/widget/ImageButton;

    .line 13
    .line 14
    const v1, 0x7f080484

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private initPresenter()V
    .locals 2

    .line 1
    new-instance v0, Lh6/P;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->p:Z

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lh6/P;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 9
    .line 10
    invoke-virtual {v0, p0, p0}, Lh6/P;->setView(Lt5/U$a;Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->n:Landroid/widget/ImageButton;

    .line 11
    .line 12
    new-instance v1, Lh6/K;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lh6/K;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a03ed

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/ImageButton;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->j:Landroid/widget/ImageButton;

    .line 30
    .line 31
    const v0, 0x7f0a03ec

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/widget/ImageButton;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->k:Landroid/widget/ImageButton;

    .line 41
    .line 42
    const v0, 0x7f0a02ce

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/EditText;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 52
    .line 53
    const v0, 0x7f0a03bd

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/LinearLayout;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->d:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    const v0, 0x7f0a076d

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 74
    .line 75
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/high16 v1, 0x42040000    # 33.0f

    .line 80
    .line 81
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    sub-int/2addr v0, v1

    .line 86
    div-int/lit8 v0, v0, 0x4

    .line 87
    .line 88
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->c:I

    .line 89
    .line 90
    const v0, 0x7f0a09f5

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 100
    .line 101
    const/4 v1, 0x3

    .line 102
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Lcom/auraudio/music/ui/adapters3/v;

    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->h:Ljava/util/List;

    .line 112
    .line 113
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 119
    .line 120
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method private synthetic lambda$initButtonListener$1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 2
    .line 3
    invoke-virtual {p1}, Lh6/P;->onClickSearchButton()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->toggleInputMethod()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$initButtonListener$2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 2
    .line 3
    invoke-virtual {p1}, Lh6/P;->onClickCleanSearchButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$initButtonListener$3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->toggleInputMethod()V

    .line 2
    .line 3
    .line 4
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

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->m:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private showInputMethod(Landroid/view/inputmethod/InputMethodManager;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->O:Z

    .line 24
    .line 25
    return-void
.end method

.method private toggleInputMethod()V
    .locals 2

    .line 1
    const-string v0, "input_method"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->O:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->hideInputMethod(Landroid/view/inputmethod/InputMethodManager;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->showInputMethod(Landroid/view/inputmethod/InputMethodManager;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method private updateFragmentUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->h:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->h:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_5

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->h:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 22
    .line 23
    instance-of v2, v1, LM6/d2;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v1, LM6/d2;

    .line 28
    .line 29
    invoke-virtual {v1}, LM6/d2;->updateUIForCall()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    instance-of v2, v1, LM6/L1;

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    check-cast v1, LM6/L1;

    .line 38
    .line 39
    invoke-virtual {v1}, LM6/L1;->updateUIForCall()V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    instance-of v2, v1, LM6/G1;

    .line 44
    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    check-cast v1, LM6/G1;

    .line 48
    .line 49
    invoke-virtual {v1}, LM6/G1;->updateUIForCall()V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    instance-of v2, v1, LM6/Q1;

    .line 54
    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    check-cast v1, LM6/Q1;

    .line 58
    .line 59
    invoke-virtual {v1}, LM6/Q1;->updateUIForCall()V

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_5
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->Q:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method public static updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-ne p2, v1, :cond_1

    .line 7
    .line 8
    const p2, 0x7f13035a

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-nez p2, :cond_4

    .line 20
    .line 21
    if-nez p3, :cond_2

    .line 22
    .line 23
    const p2, 0x7f1305dd

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p2, 0x2

    .line 35
    if-ne p4, p2, :cond_3

    .line 36
    .line 37
    const p2, 0x7f1305dc

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-array p3, v1, [Ljava/lang/Object;

    .line 49
    .line 50
    aput-object p2, p3, v0

    .line 51
    .line 52
    invoke-static {p0, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    const p2, 0x7f1304a6

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-array p3, v1, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object p2, p3, v0

    .line 74
    .line 75
    invoke-static {p0, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_0
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->lambda$initButtonListener$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->lambda$initButtonListener$3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->lambda$initButtonListener$2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public J3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public L3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->I:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public M3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->E:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public N3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public cleanSearchEditText()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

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

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->d(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->d(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->d(I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->d(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->b()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->E:Ljava/lang/String;

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->b()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->H:Ljava/lang/String;

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->b()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->I:Ljava/lang/String;

    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$l;->b()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->K:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->s:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 64
    .line 65
    invoke-virtual {p1}, Landroidx/drawerlayout/widget/DrawerLayout;->h()V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 69
    .line 70
    invoke-virtual {p1}, Lh6/P;->onClickSearchButton()V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x7f0a028a
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->q:I

    .line 5
    .line 6
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->Q3()V

    .line 11
    .line 12
    .line 13
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->q:I

    .line 16
    .line 17
    :cond_0
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->updatePlayBar(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d005c

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "isStream"

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->p:Z

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->initUI()V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->O3()V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->initButtonListener()V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->initBottomPlayBar()V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->initPresenter()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/4 v0, 0x2

    .line 43
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->initFoucsMove()V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->P3()V

    .line 56
    .line 57
    .line 58
    const p1, 0x7f0a09e9

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh6/P;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->removeBottomPlayBar()V

    .line 7
    .line 8
    .line 9
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lh6/P;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->updateFragmentUI()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public openDrawer()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->s:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->t:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->M(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateFragmentDatas(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->h:Ljava/util/List;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updateMenuView(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->a:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->d:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 11
    .line 12
    .line 13
    const/high16 v0, 0x42180000    # 38.0f

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_3

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    new-instance v5, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 42
    .line 43
    invoke-direct {v5, p0}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    iput-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/4 v7, 0x1

    .line 53
    sub-int/2addr v6, v7

    .line 54
    if-ne v3, v6, :cond_0

    .line 55
    .line 56
    move v6, v0

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    const/4 v6, 0x0

    .line 59
    :goto_1
    invoke-virtual {v5, v0, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    sub-int/2addr v8, v7

    .line 77
    if-ne v3, v8, :cond_1

    .line 78
    .line 79
    move v8, v0

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    const/4 v8, 0x0

    .line 82
    :goto_2
    invoke-virtual {v6, v0, v8}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 83
    .line 84
    .line 85
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 86
    .line 87
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 91
    .line 92
    invoke-virtual {v6, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_2

    .line 100
    .line 101
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->d:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    invoke-virtual {v6, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 104
    .line 105
    .line 106
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 107
    .line 108
    invoke-virtual {v6, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 109
    .line 110
    .line 111
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 112
    .line 113
    invoke-virtual {v6, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 117
    .line 118
    invoke-direct {p0, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V

    .line 119
    .line 120
    .line 121
    :cond_2
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->d:Landroid/widget/LinearLayout;

    .line 122
    .line 123
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 124
    .line 125
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 126
    .line 127
    .line 128
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->e:Ljava/util/HashMap;

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 139
    .line 140
    invoke-virtual {v5, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 147
    .line 148
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->updateSelectPosition(I)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->i:Lh6/P;

    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->e:Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Lh6/P;->initMenuListener(Ljava/util/HashMap;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public updateSearchEditTextString(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->l:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->X:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->e:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->X:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method
