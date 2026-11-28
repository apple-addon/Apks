.class public Lcom/auraudio/music/ui/widgets/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/D$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/a$i;
    }
.end annotation


# static fields
.field public static final C:Lorg/apache/log4j/Logger;

.field public static final D:I = 0x1

.field public static E:J


# instance fields
.field public a:Landroid/app/Activity;

.field public b:LP6/A;

.field public c:Landroid/widget/EditText;

.field public d:Landroid/widget/EditText;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/Button;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Lt5/D;

.field public j:Landroid/widget/ImageView;

.field public k:Landroid/widget/ImageView;

.field public l:Landroid/widget/ImageView;

.field public m:Landroid/widget/ImageView;

.field public n:Landroid/view/View;

.field public o:Landroid/view/View;

.field public p:Landroid/view/View;

.field public q:Landroid/view/View;

.field public r:Lp9/b;

.field public s:Landroid/widget/ImageButton;

.field public t:Landroid/app/Dialog;

.field public u:Landroid/view/View;

.field public v:Landroid/widget/LinearLayout;

.field public w:Landroid/widget/ImageView;

.field public x:Landroid/widget/RelativeLayout;

.field public y:Landroid/widget/TextView;

.field public z:Landroid/widget/CheckBox;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/ui/widgets/a;->C:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    sput-wide v0, Lcom/auraudio/music/ui/widgets/a;->E:J

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/a;->n()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private A(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 8
    .line 9
    const v1, 0x7f080307

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 21
    .line 22
    const v1, 0x7f080306

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/widgets/a;->u(Z)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/widgets/a;->v(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/a;)Lt5/D;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->s:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->f:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->j:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->k:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/ui/widgets/a;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/a;->l:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method private l()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->r:Lp9/b;

    .line 2
    .line 3
    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    .line 4
    .line 5
    filled-new-array {v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/ui/widgets/a$f;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/widgets/a$f;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lcom/auraudio/music/ui/widgets/a$g;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/widgets/a$g;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->f:Landroid/widget/Button;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->g:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->h:Landroid/widget/TextView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->j:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->k:Landroid/widget/ImageView;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->l:Landroid/widget/ImageView;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->m:Landroid/widget/ImageView;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private q()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-interface {v0, p0, v1}, Lt5/D;->setView(Lt5/D$a;Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private s(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, LP6/r0;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LP6/r0;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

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
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ImageButton;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->s:Landroid/widget/ImageButton;

    .line 28
    .line 29
    new-instance v1, LP6/s0;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LP6/s0;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a02c0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/EditText;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

    .line 55
    .line 56
    const v1, 0x7f130256

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHint(I)V

    .line 60
    .line 61
    .line 62
    :cond_0
    const v0, 0x7f0a02c7

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/widget/EditText;

    .line 70
    .line 71
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 72
    .line 73
    const v0, 0x7f0a03f5

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Landroid/widget/ImageButton;

    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 83
    .line 84
    const v0, 0x7f0a011f

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroid/widget/Button;

    .line 92
    .line 93
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->f:Landroid/widget/Button;

    .line 94
    .line 95
    const v0, 0x7f0a0938

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Landroid/widget/TextView;

    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->g:Landroid/widget/TextView;

    .line 105
    .line 106
    const v0, 0x7f0a0960

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Landroid/widget/TextView;

    .line 114
    .line 115
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->h:Landroid/widget/TextView;

    .line 116
    .line 117
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_1

    .line 122
    .line 123
    const v1, 0x7f130575

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    const v1, 0x7f130578

    .line 128
    .line 129
    .line 130
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 131
    .line 132
    .line 133
    const v0, 0x7f0a045b

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Landroid/widget/ImageView;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->j:Landroid/widget/ImageView;

    .line 143
    .line 144
    const v0, 0x7f0a0461

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/widget/ImageView;

    .line 152
    .line 153
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->k:Landroid/widget/ImageView;

    .line 154
    .line 155
    const v0, 0x7f0a0463

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Landroid/widget/ImageView;

    .line 163
    .line 164
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->l:Landroid/widget/ImageView;

    .line 165
    .line 166
    const v0, 0x7f0a0457

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Landroid/widget/ImageView;

    .line 174
    .line 175
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->m:Landroid/widget/ImageView;

    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->f:Landroid/widget/Button;

    .line 182
    .line 183
    const/4 v2, 0x1

    .line 184
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 185
    .line 186
    .line 187
    const v0, 0x7f0a041b

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Landroid/widget/LinearLayout;

    .line 195
    .line 196
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->v:Landroid/widget/LinearLayout;

    .line 197
    .line 198
    const v0, 0x7f0a0767

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 206
    .line 207
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->x:Landroid/widget/RelativeLayout;

    .line 208
    .line 209
    const v0, 0x7f0a06c7

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Landroid/widget/ImageView;

    .line 217
    .line 218
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->w:Landroid/widget/ImageView;

    .line 219
    .line 220
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/a;->r(Landroid/view/View;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/a;->p(Landroid/view/View;)V

    .line 224
    .line 225
    .line 226
    return-void
.end method

.method private synthetic u(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic v(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private w()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->getLastUserAccount()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v1, "hibymusic.com"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method


# virtual methods
.method public C0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 10
    .line 11
    invoke-static {}, Landroid/text/method/HideReturnsTransformationMethod;->getInstance()Landroid/text/method/HideReturnsTransformationMethod;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 20
    .line 21
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/widget/TextView;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-le v0, v1, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setSelection(I)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/widgets/a;->A(Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public T0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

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

.method public c1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public getPassword()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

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

.method public i1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->v:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->x:Landroid/widget/RelativeLayout;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final n()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 25
    .line 26
    const v2, 0x7f0d0181

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v2, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->u:Landroid/view/View;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 37
    .line 38
    const v2, 0x7f0d0180

    .line 39
    .line 40
    .line 41
    invoke-static {v0, v2, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->u:Landroid/view/View;

    .line 46
    .line 47
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->u:Landroid/view/View;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->u:Landroid/view/View;

    .line 55
    .line 56
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/widgets/a;->s(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/a;->q()V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/a;->m()V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lp9/b;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/a;->t()Landroid/app/Activity;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-direct {v0, v1}, Lp9/b;-><init>(Landroid/app/Activity;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->r:Lp9/b;

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/a;->w()V

    .line 77
    .line 78
    .line 79
    const-wide/16 v0, 0x0

    .line 80
    .line 81
    sput-wide v0, Lcom/auraudio/music/ui/widgets/a;->E:J

    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 84
    .line 85
    invoke-virtual {v0}, LP6/A;->show()V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_1

    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->u:Landroid/view/View;

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/a;->o(Landroid/view/View;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->b:LP6/A;

    .line 106
    .line 107
    new-instance v1, Lcom/auraudio/music/ui/widgets/a$a;

    .line 108
    .line 109
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/widgets/a$a;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public n0(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/a;->w:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->v:Landroid/widget/LinearLayout;

    .line 7
    .line 8
    const/16 p2, 0x8

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->x:Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final o(Landroid/view/View;)V
    .locals 5

    .line 1
    const v0, 0x7f0a09b5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    const v1, 0x7f0a09bb

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    const v2, 0x7f0a0938

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/TextView;

    .line 27
    .line 28
    const v3, 0x7f0a0960

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->s:Landroid/widget/ImageButton;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 41
    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->f:Landroid/widget/Button;

    .line 54
    .line 55
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->j:Landroid/widget/ImageView;

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 61
    .line 62
    .line 63
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->k:Landroid/widget/ImageView;

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 66
    .line 67
    .line 68
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->l:Landroid/widget/ImageView;

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v2, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p1, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->s:Landroid/widget/ImageButton;

    .line 80
    .line 81
    invoke-virtual {p0, p1, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->e:Landroid/widget/ImageButton;

    .line 85
    .line 86
    invoke-virtual {p0, p1, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->j:Landroid/widget/ImageView;

    .line 90
    .line 91
    invoke-virtual {p0, p1, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->k:Landroid/widget/ImageView;

    .line 95
    .line 96
    invoke-virtual {p0, p1, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->l:Landroid/widget/ImageView;

    .line 100
    .line 101
    invoke-virtual {p0, p1, v4}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->f:Landroid/widget/Button;

    .line 105
    .line 106
    const v2, 0x7f08044f

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/ui/widgets/a;->x(Landroid/view/View;I)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->d:Landroid/widget/EditText;

    .line 113
    .line 114
    new-instance v2, Lcom/auraudio/music/ui/widgets/a$c;

    .line 115
    .line 116
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/ui/widgets/a$c;-><init>(Lcom/auraudio/music/ui/widgets/a;Landroid/widget/RelativeLayout;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

    .line 123
    .line 124
    new-instance v1, Lcom/auraudio/music/ui/widgets/a$d;

    .line 125
    .line 126
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/ui/widgets/a$d;-><init>(Lcom/auraudio/music/ui/widgets/a;Landroid/widget/RelativeLayout;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->c:Landroid/widget/EditText;

    .line 133
    .line 134
    new-instance v0, Lcom/auraudio/music/ui/widgets/a$e;

    .line 135
    .line 136
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/a$e;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 140
    .line 141
    .line 142
    return-void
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
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lt5/D;->onClickRegisterByEmail()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/D;->onClickForgetPassword()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-interface {p1, v0}, Lt5/D;->onClickWXLogin(Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-interface {p1, v0}, Lt5/D;->onClickSinaLogin(Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-interface {p1, v0}, Lt5/D;->onClickQQLogin(Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :sswitch_5
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 68
    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-interface {p1, v0}, Lt5/D;->onClickFacebookLogin(Z)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :sswitch_6
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 82
    .line 83
    if-eqz p1, :cond_0

    .line 84
    .line 85
    invoke-interface {p1}, Lt5/D;->onClickPasswordShowSwitch()V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :sswitch_7
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->i:Lt5/D;

    .line 90
    .line 91
    if-eqz p1, :cond_0

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    invoke-interface {p1, v0}, Lt5/D;->onClickLoginButton(Z)V

    .line 100
    .line 101
    .line 102
    :cond_0
    :goto_0
    return-void

    .line 103
    :sswitch_data_0
    .sparse-switch
        0x7f0a011f -> :sswitch_7
        0x7f0a03f5 -> :sswitch_6
        0x7f0a0457 -> :sswitch_5
        0x7f0a045b -> :sswitch_4
        0x7f0a0461 -> :sswitch_3
        0x7f0a0463 -> :sswitch_2
        0x7f0a0938 -> :sswitch_1
        0x7f0a0960 -> :sswitch_0
    .end sparse-switch
.end method

.method public final p(Landroid/view/View;)V
    .locals 7

    .line 1
    const v0, 0x7f0a050d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a0508

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/widget/CheckBox;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->z:Landroid/widget/CheckBox;

    .line 28
    .line 29
    const v1, 0x7f0804c4

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const v0, 0x7f130372

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const v1, 0x7f130373

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const v2, 0x7f130769

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 75
    .line 76
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const v3, 0x7f130374

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 88
    .line 89
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    new-instance p1, Landroid/text/SpannableString;

    .line 93
    .line 94
    invoke-direct {p1, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/music/ui/widgets/a$i;

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    invoke-direct {v0, p0, v3}, Lcom/auraudio/music/ui/widgets/a$i;-><init>(Lcom/auraudio/music/ui/widgets/a;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    const/16 v5, 0x11

    .line 108
    .line 109
    invoke-virtual {p1, v0, v3, v4, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 110
    .line 111
    .line 112
    new-instance v0, Landroid/text/style/ForegroundColorSpan;

    .line 113
    .line 114
    const-string v4, "#ffd200"

    .line 115
    .line 116
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    invoke-direct {v0, v6}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    invoke-virtual {p1, v0, v3, v6, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 131
    .line 132
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-nez p1, :cond_0

    .line 140
    .line 141
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 142
    .line 143
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    new-instance p1, Landroid/text/SpannableString;

    .line 147
    .line 148
    invoke-direct {p1, v2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 149
    .line 150
    .line 151
    new-instance v0, Lcom/auraudio/music/ui/widgets/a$i;

    .line 152
    .line 153
    const/4 v1, 0x1

    .line 154
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/widgets/a$i;-><init>(Lcom/auraudio/music/ui/widgets/a;I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    invoke-virtual {p1, v0, v3, v1, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 162
    .line 163
    .line 164
    new-instance v0, Landroid/text/style/ForegroundColorSpan;

    .line 165
    .line 166
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    invoke-direct {v0, v1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1}, Landroid/text/SpannableString;->length()I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    invoke-virtual {p1, v0, v3, v1, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 181
    .line 182
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 183
    .line 184
    .line 185
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 186
    .line 187
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->y:Landroid/widget/TextView;

    .line 195
    .line 196
    new-instance v0, Lcom/auraudio/music/ui/widgets/a$b;

    .line 197
    .line 198
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/a$b;-><init>(Lcom/auraudio/music/ui/widgets/a;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    return-void
.end method

.method public final r(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a01e6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->n:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a01e5

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->o:Landroid/view/View;

    .line 18
    .line 19
    const v0, 0x7f0a01e4

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->p:Landroid/view/View;

    .line 27
    .line 28
    const v0, 0x7f0a01e3

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->q:Landroid/view/View;

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    const/4 v0, 0x0

    .line 42
    const/16 v1, 0x8

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->n:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->q:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->o:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->p:Landroid/view/View;

    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->o:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->p:Landroid/view/View;

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->n:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->o:Landroid/view/View;

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->p:Landroid/view/View;

    .line 95
    .line 96
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->q:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 102
    .line 103
    .line 104
    :goto_0
    return-void
.end method

.method public t()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 2
    .line 3
    return-object v0
.end method

.method public t1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public u1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f13036d

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/widgets/a;->z(Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public x(Landroid/view/View;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/widgets/a$h;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/ui/widgets/a$h;-><init>(Lcom/auraudio/music/ui/widgets/a;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public y()V
    .locals 0

    .line 1
    return-void
.end method

.method public z(Ljava/lang/String;Z)V
    .locals 5

    .line 1
    sget-wide v0, Lcom/auraudio/music/ui/widgets/a;->E:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    sput-wide v0, Lcom/auraudio/music/ui/widgets/a;->E:J

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    sget-wide v2, Lcom/auraudio/music/ui/widgets/a;->E:J

    .line 21
    .line 22
    sub-long/2addr v0, v2

    .line 23
    const-wide/16 v2, 0x3e8

    .line 24
    .line 25
    div-long/2addr v0, v2

    .line 26
    const-wide/16 v2, 0x1f4

    .line 27
    .line 28
    cmp-long v4, v0, v2

    .line 29
    .line 30
    if-lez v4, :cond_3

    .line 31
    .line 32
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/a;->a:Landroid/app/Activity;

    .line 37
    .line 38
    invoke-static {v0, p1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 43
    .line 44
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/a;->t:Landroid/app/Dialog;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 61
    .line 62
    .line 63
    :cond_3
    return-void
.end method
