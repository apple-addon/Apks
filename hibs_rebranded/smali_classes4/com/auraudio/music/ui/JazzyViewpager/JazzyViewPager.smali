.class public Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;
.super Landroidx/viewpager/widget/ViewPager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;,
        Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;
    }
.end annotation


# static fields
.field public static final ob:Ljava/lang/String; = "JazzyViewPager"

.field public static pb:I = -0x1

.field public static final qb:F = 0.5f

.field public static final rb:F = 0.5f

.field public static final sb:F = 15.0f

.field public static final tb:Z


# instance fields
.field public Ya:Z

.field public Za:Z

.field public ab:Z

.field public bb:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

.field public cb:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

.field public eb:I

.field public fb:Landroid/view/View;

.field public gb:Landroid/view/View;

.field public hb:F

.field public ib:F

.field public jb:F

.field public kb:Landroid/graphics/Matrix;

.field public lb:Landroid/graphics/Camera;

.field public mb:[F

.field public nb:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->tb:Z

    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/viewpager/widget/ViewPager;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Ya:Z

    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Za:Z

    .line 5
    iput-boolean v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ab:Z

    .line 6
    sget-object v2, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    iput-object v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->bb:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    .line 7
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->cb:Ljava/util/HashMap;

    .line 8
    new-instance v2, Landroid/graphics/Matrix;

    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    iput-object v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->kb:Landroid/graphics/Matrix;

    .line 9
    new-instance v2, Landroid/graphics/Camera;

    invoke-direct {v2}, Landroid/graphics/Camera;-><init>()V

    iput-object v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->lb:Landroid/graphics/Camera;

    const/4 v2, 0x2

    .line 10
    new-array v3, v2, [F

    iput-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->mb:[F

    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 12
    sget-object v3, Lcom/auraudio/music/R$styleable;->JazzyViewPager:[I

    invoke-virtual {p1, p2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x3

    .line 13
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f030004

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v3

    .line 15
    aget-object p2, v3, p2

    invoke-static {p2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;->valueOf(Ljava/lang/String;)Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setTransitionEffect(Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;)V

    .line 16
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setFadeEnabled(Z)V

    .line 17
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setOutlineEnabled(Z)V

    const/4 p2, -0x1

    .line 18
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setOutlineColor(I)V

    .line 19
    sget-object p2, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$a;->a:[I

    iget-object v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->bb:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget p2, p2, v1

    if-eq p2, v0, :cond_0

    if-eq p2, v2, :cond_0

    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setFadeEnabled(Z)V

    .line 21
    :goto_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public B(IFI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    cmpl-float v0, p2, v2

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->eb:I

    .line 17
    .line 18
    if-ne p1, v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->b:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 24
    .line 25
    :goto_0
    iput-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 26
    .line 27
    :cond_1
    iget v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->eb:I

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x1

    .line 31
    if-ne p1, v0, :cond_2

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const/4 v0, 0x0

    .line 36
    :goto_1
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 37
    .line 38
    sget-object v6, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 39
    .line 40
    if-ne v5, v6, :cond_3

    .line 41
    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    sget-object v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->b:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    sget-object v7, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->b:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 50
    .line 51
    if-ne v5, v7, :cond_4

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    iput-object v6, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 56
    .line 57
    :cond_4
    :goto_2
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->n0(F)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    goto :goto_3

    .line 65
    :cond_5
    move v0, p2

    .line 66
    :goto_3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->l0(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    iput-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 71
    .line 72
    add-int/lit8 v5, p1, 0x1

    .line 73
    .line 74
    invoke-virtual {p0, v5}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->l0(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iput-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 79
    .line 80
    iget-boolean v6, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Za:Z

    .line 81
    .line 82
    if-eqz v6, :cond_6

    .line 83
    .line 84
    iget-object v6, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {p0, v6, v5, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->b0(Landroid/view/View;Landroid/view/View;F)V

    .line 87
    .line 88
    .line 89
    :cond_6
    iget-boolean v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ab:Z

    .line 90
    .line 91
    if-eqz v5, :cond_7

    .line 92
    .line 93
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 94
    .line 95
    iget-object v6, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 96
    .line 97
    invoke-virtual {p0, v5, v6}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->e0(Landroid/view/View;Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    :cond_7
    sget-object v5, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$a;->a:[I

    .line 101
    .line 102
    iget-object v6, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->bb:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    .line 103
    .line 104
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    aget v5, v5, v6

    .line 109
    .line 110
    packed-switch v5, :pswitch_data_0

    .line 111
    .line 112
    .line 113
    :pswitch_0
    goto :goto_5

    .line 114
    :pswitch_1
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 115
    .line 116
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 117
    .line 118
    invoke-virtual {p0, v3, v4, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Z(Landroid/view/View;Landroid/view/View;F)V

    .line 119
    .line 120
    .line 121
    goto :goto_5

    .line 122
    :pswitch_2
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 123
    .line 124
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 125
    .line 126
    invoke-virtual {p0, v4, v5, v0, v3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->f0(Landroid/view/View;Landroid/view/View;FZ)V

    .line 127
    .line 128
    .line 129
    goto :goto_5

    .line 130
    :pswitch_3
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 131
    .line 132
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 133
    .line 134
    invoke-virtual {p0, v3, v5, v0, v4}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->f0(Landroid/view/View;Landroid/view/View;FZ)V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :pswitch_4
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 139
    .line 140
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 141
    .line 142
    invoke-virtual {p0, v3, v5, v0, v4}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->j0(Landroid/view/View;Landroid/view/View;FZ)V

    .line 143
    .line 144
    .line 145
    goto :goto_5

    .line 146
    :pswitch_5
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 147
    .line 148
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 149
    .line 150
    invoke-virtual {p0, v3, v4, v0, p3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->c0(Landroid/view/View;Landroid/view/View;FI)V

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :pswitch_6
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 155
    .line 156
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 157
    .line 158
    invoke-virtual {p0, v3, v4, p2, p3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->d0(Landroid/view/View;Landroid/view/View;FI)V

    .line 159
    .line 160
    .line 161
    goto :goto_5

    .line 162
    :pswitch_7
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 163
    .line 164
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 165
    .line 166
    invoke-virtual {p0, v4, v5, v0, v3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->a0(Landroid/view/View;Landroid/view/View;FZ)V

    .line 167
    .line 168
    .line 169
    goto :goto_5

    .line 170
    :pswitch_8
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 171
    .line 172
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 173
    .line 174
    invoke-virtual {p0, v3, v5, v0, v4}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->a0(Landroid/view/View;Landroid/view/View;FZ)V

    .line 175
    .line 176
    .line 177
    goto :goto_5

    .line 178
    :pswitch_9
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 179
    .line 180
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 181
    .line 182
    invoke-virtual {p0, v3, v4, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->i0(Landroid/view/View;Landroid/view/View;F)V

    .line 183
    .line 184
    .line 185
    goto :goto_5

    .line 186
    :pswitch_a
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 187
    .line 188
    iget-object v5, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 189
    .line 190
    invoke-virtual {p0, v4, v5, v0, v3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->j0(Landroid/view/View;Landroid/view/View;FZ)V

    .line 191
    .line 192
    .line 193
    goto :goto_5

    .line 194
    :goto_4
    :pswitch_b
    iget-object v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->fb:Landroid/view/View;

    .line 195
    .line 196
    iget-object v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->gb:Landroid/view/View;

    .line 197
    .line 198
    invoke-virtual {p0, v3, v4, v0, p3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->h0(Landroid/view/View;Landroid/view/View;FI)V

    .line 199
    .line 200
    .line 201
    :goto_5
    invoke-super {p0, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager;->B(IFI)V

    .line 202
    .line 203
    .line 204
    cmpl-float p1, v0, v2

    .line 205
    .line 206
    if-nez p1, :cond_8

    .line 207
    .line 208
    invoke-virtual {p0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->k0()V

    .line 209
    .line 210
    .line 211
    iput-object v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 212
    .line 213
    :cond_8
    return-void

    .line 214
    nop

    .line 215
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public X(Landroid/view/View;ILandroidx/viewpager/widget/ViewPager$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->r0(Landroid/view/View;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-super {p0, p1, p2, p3}, Landroidx/viewpager/widget/ViewPager;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Y(Landroid/view/View;Landroidx/viewpager/widget/ViewPager$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->r0(Landroid/view/View;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Z(Landroid/view/View;Landroid/view/View;F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    int-to-float v2, v2

    .line 19
    invoke-static {p1, v2}, LJ7/a;->p(Landroid/view/View;F)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 23
    .line 24
    .line 25
    const/high16 v2, 0x3f800000    # 1.0f

    .line 26
    .line 27
    sub-float/2addr v2, p3

    .line 28
    invoke-static {p1, v2}, LJ7/a;->u(Landroid/view/View;F)V

    .line 29
    .line 30
    .line 31
    :cond_0
    if-eqz p2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 34
    .line 35
    .line 36
    invoke-static {p2, v1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 37
    .line 38
    .line 39
    invoke-static {p2, v1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 40
    .line 41
    .line 42
    invoke-static {p2, p3}, LJ7/a;->u(Landroid/view/View;F)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final a0(Landroid/view/View;Landroid/view/View;FZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_3

    .line 6
    .line 7
    const/high16 v0, 0x3f000000    # 0.5f

    .line 8
    .line 9
    const/high16 v1, -0x3d4c0000    # -90.0f

    .line 10
    .line 11
    const/high16 v2, 0x42b40000    # 90.0f

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 17
    .line 18
    .line 19
    if-eqz p4, :cond_0

    .line 20
    .line 21
    const/high16 v4, 0x42b40000    # 90.0f

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/high16 v4, -0x3d4c0000    # -90.0f

    .line 25
    .line 26
    :goto_0
    mul-float v4, v4, p3

    .line 27
    .line 28
    iput v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    int-to-float v4, v4

    .line 35
    invoke-static {p1, v4}, LJ7/a;->p(Landroid/view/View;F)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    int-to-float v4, v4

    .line 43
    mul-float v4, v4, v0

    .line 44
    .line 45
    invoke-static {p1, v4}, LJ7/a;->q(Landroid/view/View;F)V

    .line 46
    .line 47
    .line 48
    iget v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 49
    .line 50
    invoke-static {p1, v4}, LJ7/a;->t(Landroid/view/View;F)V

    .line 51
    .line 52
    .line 53
    :cond_1
    if-eqz p2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, p2, v3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 56
    .line 57
    .line 58
    if-eqz p4, :cond_2

    .line 59
    .line 60
    const/high16 v1, 0x42b40000    # 90.0f

    .line 61
    .line 62
    :cond_2
    neg-float p1, v1

    .line 63
    const/high16 p4, 0x3f800000    # 1.0f

    .line 64
    .line 65
    sub-float/2addr p4, p3

    .line 66
    mul-float p1, p1, p4

    .line 67
    .line 68
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 69
    .line 70
    const/4 p1, 0x0

    .line 71
    invoke-static {p2, p1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    int-to-float p1, p1

    .line 79
    mul-float p1, p1, v0

    .line 80
    .line 81
    invoke-static {p2, p1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 82
    .line 83
    .line 84
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 85
    .line 86
    invoke-static {p2, p1}, LJ7/a;->t(Landroid/view/View;F)V

    .line 87
    .line 88
    .line 89
    :cond_3
    return-void
.end method

.method public addView(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->r0(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method

.method public addView(Landroid/view/View;I)V
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->r0(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    return-void
.end method

.method public addView(Landroid/view/View;II)V
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->r0(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    return-void
.end method

.method public b0(Landroid/view/View;Landroid/view/View;F)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    .line 5
    sub-float/2addr v0, p3

    .line 6
    invoke-static {p1, v0}, LJ7/a;->o(Landroid/view/View;F)V

    .line 7
    .line 8
    .line 9
    :cond_0
    if-eqz p2, :cond_1

    .line 10
    .line 11
    invoke-static {p2, p3}, LJ7/a;->o(Landroid/view/View;F)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method public final c0(Landroid/view/View;Landroid/view/View;FI)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_5

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/high16 v2, 0x3f000000    # 0.5f

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    const/high16 v4, 0x43340000    # 180.0f

    .line 18
    .line 19
    mul-float v4, v4, p3

    .line 20
    .line 21
    iput v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 22
    .line 23
    const/high16 v5, 0x42b40000    # 90.0f

    .line 24
    .line 25
    cmpl-float v4, v4, v5

    .line 26
    .line 27
    if-lez v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-ne v4, v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_1
    int-to-float v4, p4

    .line 43
    iput v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    int-to-float v4, v4

    .line 50
    mul-float v4, v4, v2

    .line 51
    .line 52
    invoke-static {p1, v4}, LJ7/a;->p(Landroid/view/View;F)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    int-to-float v4, v4

    .line 60
    mul-float v4, v4, v2

    .line 61
    .line 62
    invoke-static {p1, v4}, LJ7/a;->q(Landroid/view/View;F)V

    .line 63
    .line 64
    .line 65
    iget v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 66
    .line 67
    invoke-static {p1, v4}, LJ7/a;->y(Landroid/view/View;F)V

    .line 68
    .line 69
    .line 70
    iget v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 71
    .line 72
    invoke-static {p1, v4}, LJ7/a;->t(Landroid/view/View;F)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    if-eqz p2, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0, p2, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 78
    .line 79
    .line 80
    const/high16 p1, 0x3f800000    # 1.0f

    .line 81
    .line 82
    sub-float/2addr p1, p3

    .line 83
    const/high16 p3, -0x3ccc0000    # -180.0f

    .line 84
    .line 85
    mul-float p1, p1, p3

    .line 86
    .line 87
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 88
    .line 89
    const/high16 p3, -0x3d4c0000    # -90.0f

    .line 90
    .line 91
    cmpg-float p1, p1, p3

    .line 92
    .line 93
    if-gez p1, :cond_3

    .line 94
    .line 95
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-ne p1, v3, :cond_4

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    neg-int p1, p1

    .line 113
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->getPageMargin()I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    sub-int/2addr p1, p3

    .line 118
    add-int/2addr p1, p4

    .line 119
    int-to-float p1, p1

    .line 120
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 121
    .line 122
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    int-to-float p1, p1

    .line 127
    mul-float p1, p1, v2

    .line 128
    .line 129
    invoke-static {p2, p1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    int-to-float p1, p1

    .line 137
    mul-float p1, p1, v2

    .line 138
    .line 139
    invoke-static {p2, p1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 140
    .line 141
    .line 142
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 143
    .line 144
    invoke-static {p2, p1}, LJ7/a;->y(Landroid/view/View;F)V

    .line 145
    .line 146
    .line 147
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 148
    .line 149
    invoke-static {p2, p1}, LJ7/a;->t(Landroid/view/View;F)V

    .line 150
    .line 151
    .line 152
    :cond_5
    :goto_1
    return-void
.end method

.method public final d0(Landroid/view/View;Landroid/view/View;FI)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_5

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/high16 v2, 0x3f000000    # 0.5f

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    const/high16 v4, 0x43340000    # 180.0f

    .line 18
    .line 19
    mul-float v4, v4, p3

    .line 20
    .line 21
    iput v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 22
    .line 23
    const/high16 v5, 0x42b40000    # 90.0f

    .line 24
    .line 25
    cmpl-float v4, v4, v5

    .line 26
    .line 27
    if-lez v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-ne v4, v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_1
    int-to-float v4, p4

    .line 43
    iput v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    int-to-float v4, v4

    .line 50
    mul-float v4, v4, v2

    .line 51
    .line 52
    invoke-static {p1, v4}, LJ7/a;->p(Landroid/view/View;F)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    int-to-float v4, v4

    .line 60
    mul-float v4, v4, v2

    .line 61
    .line 62
    invoke-static {p1, v4}, LJ7/a;->q(Landroid/view/View;F)V

    .line 63
    .line 64
    .line 65
    iget v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 66
    .line 67
    invoke-static {p1, v4}, LJ7/a;->y(Landroid/view/View;F)V

    .line 68
    .line 69
    .line 70
    iget v4, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 71
    .line 72
    invoke-static {p1, v4}, LJ7/a;->s(Landroid/view/View;F)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    if-eqz p2, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0, p2, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 78
    .line 79
    .line 80
    const/high16 p1, 0x3f800000    # 1.0f

    .line 81
    .line 82
    sub-float/2addr p1, p3

    .line 83
    const/high16 p3, -0x3ccc0000    # -180.0f

    .line 84
    .line 85
    mul-float p1, p1, p3

    .line 86
    .line 87
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 88
    .line 89
    const/high16 p3, -0x3d4c0000    # -90.0f

    .line 90
    .line 91
    cmpg-float p1, p1, p3

    .line 92
    .line 93
    if-gez p1, :cond_3

    .line 94
    .line 95
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-ne p1, v3, :cond_4

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    neg-int p1, p1

    .line 113
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->getPageMargin()I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    sub-int/2addr p1, p3

    .line 118
    add-int/2addr p1, p4

    .line 119
    int-to-float p1, p1

    .line 120
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 121
    .line 122
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    int-to-float p1, p1

    .line 127
    mul-float p1, p1, v2

    .line 128
    .line 129
    invoke-static {p2, p1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    int-to-float p1, p1

    .line 137
    mul-float p1, p1, v2

    .line 138
    .line 139
    invoke-static {p2, p1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 140
    .line 141
    .line 142
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 143
    .line 144
    invoke-static {p2, p1}, LJ7/a;->y(Landroid/view/View;F)V

    .line 145
    .line 146
    .line 147
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 148
    .line 149
    invoke-static {p2, p1}, LJ7/a;->s(Landroid/view/View;F)V

    .line 150
    .line 151
    .line 152
    :cond_5
    :goto_1
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Ya:Z

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 7
    .line 8
    .line 9
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    :catch_0
    :cond_0
    return v0
.end method

.method public e0(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 7
    .line 8
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 9
    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 18
    .line 19
    .line 20
    check-cast p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->setOutlineAlpha(F)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p2, :cond_4

    .line 26
    .line 27
    invoke-virtual {p0, p2, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 28
    .line 29
    .line 30
    check-cast p2, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->setOutlineAlpha(F)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    if-eqz p1, :cond_3

    .line 37
    .line 38
    check-cast p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->start()V

    .line 41
    .line 42
    .line 43
    :cond_3
    if-eqz p2, :cond_4

    .line 44
    .line 45
    check-cast p2, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->start()V

    .line 48
    .line 49
    .line 50
    :cond_4
    :goto_0
    return-void
.end method

.method public final f0(Landroid/view/View;Landroid/view/View;FZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 8
    .line 9
    sget-object v4, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 10
    .line 11
    if-eq v3, v4, :cond_7

    .line 12
    .line 13
    const-wide v5, 0x4066800000000000L    # 180.0

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const-wide v7, 0x400921fb54442d18L    # Math.PI

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    const/high16 v9, 0x41700000    # 15.0f

    .line 24
    .line 25
    const/4 v11, 0x1

    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {v0, v1, v11}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 29
    .line 30
    .line 31
    if-eqz p4, :cond_0

    .line 32
    .line 33
    const/4 v12, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v12, -0x1

    .line 36
    :goto_0
    int-to-float v12, v12

    .line 37
    mul-float v13, p3, v9

    .line 38
    .line 39
    mul-float v12, v12, v13

    .line 40
    .line 41
    iput v12, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 42
    .line 43
    if-eqz p4, :cond_1

    .line 44
    .line 45
    const/4 v12, -0x1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v12, 0x1

    .line 48
    :goto_1
    int-to-float v12, v12

    .line 49
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 50
    .line 51
    .line 52
    move-result v13

    .line 53
    int-to-double v13, v13

    .line 54
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 55
    .line 56
    .line 57
    move-result v15

    .line 58
    int-to-double v9, v15

    .line 59
    iget v15, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 60
    .line 61
    float-to-double v3, v15

    .line 62
    mul-double v3, v3, v7

    .line 63
    .line 64
    div-double/2addr v3, v5

    .line 65
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v3

    .line 69
    mul-double v9, v9, v3

    .line 70
    .line 71
    sub-double/2addr v13, v9

    .line 72
    double-to-float v3, v13

    .line 73
    mul-float v12, v12, v3

    .line 74
    .line 75
    iput v12, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 76
    .line 77
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    int-to-float v3, v3

    .line 82
    const/high16 v4, 0x3f000000    # 0.5f

    .line 83
    .line 84
    mul-float v3, v3, v4

    .line 85
    .line 86
    invoke-static {v1, v3}, LJ7/a;->p(Landroid/view/View;F)V

    .line 87
    .line 88
    .line 89
    if-eqz p4, :cond_2

    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    int-to-float v3, v3

    .line 98
    :goto_2
    invoke-static {v1, v3}, LJ7/a;->q(Landroid/view/View;F)V

    .line 99
    .line 100
    .line 101
    iget v3, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 102
    .line 103
    invoke-static {v1, v3}, LJ7/a;->z(Landroid/view/View;F)V

    .line 104
    .line 105
    .line 106
    iget v3, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 107
    .line 108
    invoke-static {v1, v3}, LJ7/a;->r(Landroid/view/View;F)V

    .line 109
    .line 110
    .line 111
    :cond_3
    if-eqz v2, :cond_7

    .line 112
    .line 113
    invoke-virtual {v0, v2, v11}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 114
    .line 115
    .line 116
    if-eqz p4, :cond_4

    .line 117
    .line 118
    const/4 v1, 0x1

    .line 119
    goto :goto_3

    .line 120
    :cond_4
    const/4 v1, -0x1

    .line 121
    :goto_3
    int-to-float v1, v1

    .line 122
    const/high16 v3, -0x3e900000    # -15.0f

    .line 123
    .line 124
    const/high16 v4, 0x41700000    # 15.0f

    .line 125
    .line 126
    mul-float v4, v4, p3

    .line 127
    .line 128
    add-float/2addr v4, v3

    .line 129
    mul-float v1, v1, v4

    .line 130
    .line 131
    iput v1, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 132
    .line 133
    if-eqz p4, :cond_5

    .line 134
    .line 135
    const/4 v10, -0x1

    .line 136
    goto :goto_4

    .line 137
    :cond_5
    const/4 v10, 0x1

    .line 138
    :goto_4
    int-to-float v1, v10

    .line 139
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    int-to-double v3, v3

    .line 144
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    int-to-double v9, v9

    .line 149
    iget v11, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 150
    .line 151
    float-to-double v11, v11

    .line 152
    mul-double v11, v11, v7

    .line 153
    .line 154
    div-double/2addr v11, v5

    .line 155
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 156
    .line 157
    .line 158
    move-result-wide v5

    .line 159
    mul-double v9, v9, v5

    .line 160
    .line 161
    sub-double/2addr v3, v9

    .line 162
    double-to-float v3, v3

    .line 163
    mul-float v1, v1, v3

    .line 164
    .line 165
    iput v1, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 166
    .line 167
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    int-to-float v1, v1

    .line 172
    const/high16 v3, 0x3f000000    # 0.5f

    .line 173
    .line 174
    mul-float v1, v1, v3

    .line 175
    .line 176
    invoke-static {v2, v1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 177
    .line 178
    .line 179
    if-eqz p4, :cond_6

    .line 180
    .line 181
    const/4 v3, 0x0

    .line 182
    goto :goto_5

    .line 183
    :cond_6
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    int-to-float v3, v1

    .line 188
    :goto_5
    invoke-static {v2, v3}, LJ7/a;->q(Landroid/view/View;F)V

    .line 189
    .line 190
    .line 191
    iget v1, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 192
    .line 193
    invoke-static {v2, v1}, LJ7/a;->z(Landroid/view/View;F)V

    .line 194
    .line 195
    .line 196
    iget v1, v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 197
    .line 198
    invoke-static {v2, v1}, LJ7/a;->r(Landroid/view/View;F)V

    .line 199
    .line 200
    .line 201
    :cond_7
    return-void
.end method

.method public g0(IF)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const-wide v0, 0x401921fb54442d18L    # 6.283185307179586

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    float-to-double p1, p2

    .line 13
    mul-double p1, p1, v0

    .line 14
    .line 15
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 20
    .line 21
    sub-double/2addr v0, p1

    .line 22
    double-to-float p1, v0

    .line 23
    const/high16 p2, 0x40000000    # 2.0f

    .line 24
    .line 25
    div-float/2addr p1, p2

    .line 26
    const/high16 p2, 0x41f00000    # 30.0f

    .line 27
    .line 28
    mul-float p1, p1, p2

    .line 29
    .line 30
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 31
    .line 32
    iget-object p2, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 33
    .line 34
    sget-object v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 35
    .line 36
    if-ne p2, v0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    neg-float p1, p1

    .line 40
    :goto_0
    invoke-static {p0, p1}, LJ7/a;->t(Landroid/view/View;F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    int-to-float p1, p1

    .line 48
    const/high16 p2, 0x3f000000    # 0.5f

    .line 49
    .line 50
    mul-float p1, p1, p2

    .line 51
    .line 52
    invoke-static {p0, p1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    int-to-float p1, p1

    .line 60
    mul-float p1, p1, p2

    .line 61
    .line 62
    invoke-static {p0, p1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public getFadeEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Za:Z

    .line 2
    .line 3
    return v0
.end method

.method public h0(Landroid/view/View;Landroid/view/View;FI)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 11
    .line 12
    .line 13
    const/high16 v0, 0x3f000000    # 0.5f

    .line 14
    .line 15
    mul-float p3, p3, v0

    .line 16
    .line 17
    add-float/2addr p3, v0

    .line 18
    iput p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    neg-int p3, p3

    .line 25
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->getPageMargin()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sub-int/2addr p3, v0

    .line 30
    add-int/2addr p3, p4

    .line 31
    int-to-float p3, p3

    .line 32
    iput p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 33
    .line 34
    iget p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 35
    .line 36
    invoke-static {p2, p3}, LJ7/a;->u(Landroid/view/View;F)V

    .line 37
    .line 38
    .line 39
    iget p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 40
    .line 41
    invoke-static {p2, p3}, LJ7/a;->v(Landroid/view/View;F)V

    .line 42
    .line 43
    .line 44
    iget p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 45
    .line 46
    invoke-static {p2, p3}, LJ7/a;->y(Landroid/view/View;F)V

    .line 47
    .line 48
    .line 49
    :cond_0
    if-eqz p1, :cond_1

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public i0(Landroid/view/View;Landroid/view/View;F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 11
    .line 12
    .line 13
    const/high16 v1, 0x41f00000    # 30.0f

    .line 14
    .line 15
    mul-float v1, v1, p3

    .line 16
    .line 17
    iput v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {p0, v1, v2, v3}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->m0(FII)F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    div-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    int-to-float v1, v1

    .line 40
    invoke-static {p1, v1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    div-int/lit8 v1, v1, 0x2

    .line 48
    .line 49
    int-to-float v1, v1

    .line 50
    invoke-static {p1, v1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 51
    .line 52
    .line 53
    iget v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 54
    .line 55
    invoke-static {p1, v1}, LJ7/a;->y(Landroid/view/View;F)V

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 59
    .line 60
    invoke-static {p1, v1}, LJ7/a;->t(Landroid/view/View;F)V

    .line 61
    .line 62
    .line 63
    const-string v1, "Left"

    .line 64
    .line 65
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->o0(Landroid/view/View;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    if-eqz p2, :cond_1

    .line 69
    .line 70
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 71
    .line 72
    .line 73
    const/high16 p1, 0x3f800000    # 1.0f

    .line 74
    .line 75
    sub-float/2addr p1, p3

    .line 76
    const/high16 p3, -0x3e100000    # -30.0f

    .line 77
    .line 78
    mul-float p1, p1, p3

    .line 79
    .line 80
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {p0, p1, p3, v0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->m0(FII)F

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    iput p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 95
    .line 96
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    int-to-float p1, p1

    .line 101
    const/high16 p3, 0x3f000000    # 0.5f

    .line 102
    .line 103
    mul-float p1, p1, p3

    .line 104
    .line 105
    invoke-static {p2, p1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    int-to-float p1, p1

    .line 113
    mul-float p1, p1, p3

    .line 114
    .line 115
    invoke-static {p2, p1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 116
    .line 117
    .line 118
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ib:F

    .line 119
    .line 120
    invoke-static {p2, p1}, LJ7/a;->y(Landroid/view/View;F)V

    .line 121
    .line 122
    .line 123
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->hb:F

    .line 124
    .line 125
    invoke-static {p2, p1}, LJ7/a;->t(Landroid/view/View;F)V

    .line 126
    .line 127
    .line 128
    const-string p1, "Right"

    .line 129
    .line 130
    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->o0(Landroid/view/View;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_1
    return-void
.end method

.method public final j0(Landroid/view/View;Landroid/view/View;FZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->db:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$b;

    .line 4
    .line 5
    if-eq v0, v1, :cond_3

    .line 6
    .line 7
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/high16 v2, 0x3f000000    # 0.5f

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    const/high16 v3, 0x3f800000    # 1.0f

    .line 18
    .line 19
    if-eqz p4, :cond_0

    .line 20
    .line 21
    sub-float/2addr v3, p3

    .line 22
    mul-float v3, v3, v2

    .line 23
    .line 24
    add-float/2addr v3, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sub-float/2addr v3, p3

    .line 27
    mul-float v3, v3, v2

    .line 28
    .line 29
    sub-float v3, v0, v3

    .line 30
    .line 31
    :goto_0
    iput v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    int-to-float v3, v3

    .line 38
    mul-float v3, v3, v2

    .line 39
    .line 40
    invoke-static {p1, v3}, LJ7/a;->p(Landroid/view/View;F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    int-to-float v3, v3

    .line 48
    mul-float v3, v3, v2

    .line 49
    .line 50
    invoke-static {p1, v3}, LJ7/a;->q(Landroid/view/View;F)V

    .line 51
    .line 52
    .line 53
    iget v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 54
    .line 55
    invoke-static {p1, v3}, LJ7/a;->u(Landroid/view/View;F)V

    .line 56
    .line 57
    .line 58
    iget v3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 59
    .line 60
    invoke-static {p1, v3}, LJ7/a;->v(Landroid/view/View;F)V

    .line 61
    .line 62
    .line 63
    :cond_1
    if-eqz p2, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0, p2, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->p0(Landroid/view/View;Z)V

    .line 66
    .line 67
    .line 68
    if-eqz p4, :cond_2

    .line 69
    .line 70
    mul-float p3, p3, v2

    .line 71
    .line 72
    add-float/2addr p3, v2

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    mul-float p3, p3, v2

    .line 75
    .line 76
    sub-float p3, v0, p3

    .line 77
    .line 78
    :goto_1
    iput p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 79
    .line 80
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    int-to-float p1, p1

    .line 85
    mul-float p1, p1, v2

    .line 86
    .line 87
    invoke-static {p2, p1}, LJ7/a;->p(Landroid/view/View;F)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    int-to-float p1, p1

    .line 95
    mul-float p1, p1, v2

    .line 96
    .line 97
    invoke-static {p2, p1}, LJ7/a;->q(Landroid/view/View;F)V

    .line 98
    .line 99
    .line 100
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 101
    .line 102
    invoke-static {p2, p1}, LJ7/a;->u(Landroid/view/View;F)V

    .line 103
    .line 104
    .line 105
    iget p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->jb:F

    .line 106
    .line 107
    invoke-static {p2, p1}, LJ7/a;->v(Landroid/view/View;F)V

    .line 108
    .line 109
    .line 110
    :cond_3
    return-void
.end method

.method public final k0()V
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    sget-boolean v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->tb:Z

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
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-ge v1, v2, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroid/view/View;->getLayerType()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v2, v0, v3}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return-void
.end method

.method public l0(I)Landroid/view/View;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->cb:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x0

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ge v2, v3, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v1, v3, p1}, Lg1/a;->isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    return-object v3

    .line 37
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return-object v0
.end method

.method public m0(FII)F
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->kb:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->lb:Landroid/graphics/Camera;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Camera;->save()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->lb:Landroid/graphics/Camera;

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/graphics/Camera;->rotateY(F)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->lb:Landroid/graphics/Camera;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->kb:Landroid/graphics/Matrix;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/graphics/Camera;->getMatrix(Landroid/graphics/Matrix;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->lb:Landroid/graphics/Camera;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/graphics/Camera;->restore()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->kb:Landroid/graphics/Matrix;

    .line 33
    .line 34
    neg-int v1, p2

    .line 35
    int-to-float v1, v1

    .line 36
    const/high16 v2, 0x3f000000    # 0.5f

    .line 37
    .line 38
    mul-float v1, v1, v2

    .line 39
    .line 40
    neg-int v3, p3

    .line 41
    int-to-float v3, v3

    .line 42
    mul-float v3, v3, v2

    .line 43
    .line 44
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->kb:Landroid/graphics/Matrix;

    .line 48
    .line 49
    int-to-float p2, p2

    .line 50
    mul-float v1, p2, v2

    .line 51
    .line 52
    int-to-float p3, p3

    .line 53
    mul-float v2, v2, p3

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->mb:[F

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    aput p2, v0, v1

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    aput p3, v0, v2

    .line 65
    .line 66
    iget-object p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->kb:Landroid/graphics/Matrix;

    .line 67
    .line 68
    invoke-virtual {p3, v0}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 69
    .line 70
    .line 71
    iget-object p3, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->mb:[F

    .line 72
    .line 73
    aget p3, p3, v1

    .line 74
    .line 75
    sub-float/2addr p2, p3

    .line 76
    const/4 p3, 0x0

    .line 77
    cmpl-float p1, p1, p3

    .line 78
    .line 79
    if-lez p1, :cond_0

    .line 80
    .line 81
    const/high16 p1, 0x3f800000    # 1.0f

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 85
    .line 86
    :goto_0
    mul-float p2, p2, p1

    .line 87
    .line 88
    return p2
.end method

.method public final n0(F)Z
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    float-to-double v0, p1

    .line 6
    const-wide v2, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    cmpg-double p1, v0, v2

    .line 12
    .line 13
    if-gez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method public final o0(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Ya:Z

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/viewpager/widget/ViewPager;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 7
    .line 8
    .line 9
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    :catch_0
    :cond_0
    return v0
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Ya:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    :try_start_0
    invoke-super {p0, p1}, Landroidx/viewpager/widget/ViewPager;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return p1

    .line 12
    :catch_0
    move-exception p1

    .line 13
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    return v1
.end method

.method public final p0(Landroid/view/View;Z)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    sget-boolean v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->tb:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p2, :cond_1

    .line 7
    .line 8
    const/4 p2, 0x2

    .line 9
    goto :goto_0

    .line 10
    :cond_1
    const/4 p2, 0x0

    .line 11
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getLayerType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eq p2, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, p2, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 19
    .line 20
    .line 21
    :cond_2
    return-void
.end method

.method public q0(Ljava/lang/Object;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->cb:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final r0(Landroid/view/View;)Landroid/view/View;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ab:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/viewpager/widget/ViewPager;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 27
    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    :goto_0
    return-object p1
.end method

.method public final s0()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroidx/viewpager/widget/ViewPager;->removeView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->r0(Landroid/view/View;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-super {p0, v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public setFadeEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Za:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOutlineColor(I)V
    .locals 0

    .line 1
    sput p1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->pb:I

    .line 2
    .line 3
    return-void
.end method

.method public setOutlineEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->ab:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->s0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPagingEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->Ya:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSlidingMenu(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->nb:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    return-void
.end method

.method public setTransitionEffect(Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->bb:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    .line 2
    .line 3
    return-void
.end method
