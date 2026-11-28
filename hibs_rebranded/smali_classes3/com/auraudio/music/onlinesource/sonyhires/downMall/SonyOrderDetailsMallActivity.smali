.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;
    }
.end annotation


# static fields
.field public static final w:Lorg/apache/log4j/Logger;

.field public static final x:Ljava/lang/String; = "SonyOrderDetailsMallAct"


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/ImageButton;

.field public k:Landroid/content/Context;

.field public l:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public n:Landroid/widget/LinearLayout;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/Button;

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

.field public s:I

.field public t:Lorg/json/JSONArray;

.field public u:Landroid/app/Dialog;

.field public v:Lj6/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->w:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->s:I

    .line 6
    .line 7
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private initListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->j:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private initView()V
    .locals 3

    .line 1
    const v0, 0x7f0d0281

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a07d2

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 15
    .line 16
    new-instance v1, Lj6/k;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lj6/k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x7f0a07bf

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/ListView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->a:Landroid/widget/ListView;

    .line 34
    .line 35
    const v0, 0x7f0a0644

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/TextView;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->d:Landroid/widget/TextView;

    .line 45
    .line 46
    const v0, 0x7f0a0643

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/TextView;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->e:Landroid/widget/TextView;

    .line 56
    .line 57
    const v0, 0x7f0a0645

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->f:Landroid/widget/TextView;

    .line 67
    .line 68
    const v0, 0x7f0a094a

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/TextView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->c:Landroid/widget/TextView;

    .line 78
    .line 79
    const v1, 0x7f1300c0

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 83
    .line 84
    .line 85
    const v0, 0x7f0a03e9

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Landroid/widget/ImageButton;

    .line 93
    .line 94
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->j:Landroid/widget/ImageButton;

    .line 95
    .line 96
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;

    .line 97
    .line 98
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;

    .line 102
    .line 103
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->a:Landroid/widget/ListView;

    .line 104
    .line 105
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 106
    .line 107
    .line 108
    const v0, 0x7f0a0214

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 116
    .line 117
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 118
    .line 119
    const v1, 0x7f0a008b

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, Landroid/widget/LinearLayout;

    .line 127
    .line 128
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->n:Landroid/widget/LinearLayout;

    .line 129
    .line 130
    const v1, 0x7f0a008f

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Landroid/widget/TextView;

    .line 138
    .line 139
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->g:Landroid/widget/TextView;

    .line 140
    .line 141
    const v1, 0x7f0a0080

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Landroid/widget/TextView;

    .line 149
    .line 150
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->h:Landroid/widget/TextView;

    .line 151
    .line 152
    const v1, 0x7f0a0090

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Landroid/widget/TextView;

    .line 160
    .line 161
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->i:Landroid/widget/TextView;

    .line 162
    .line 163
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 168
    .line 169
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 170
    .line 171
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 172
    .line 173
    .line 174
    const v0, 0x7f0a0088

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Landroid/widget/ImageView;

    .line 182
    .line 183
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->o:Landroid/widget/ImageView;

    .line 184
    .line 185
    const v0, 0x7f0a011d

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Landroid/widget/Button;

    .line 193
    .line 194
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->p:Landroid/widget/Button;

    .line 195
    .line 196
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    .line 198
    .line 199
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->p:Landroid/widget/Button;

    .line 204
    .line 205
    const/4 v2, 0x1

    .line 206
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 207
    .line 208
    .line 209
    return-void
.end method

.method private synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;Lorg/json/JSONArray;)Lorg/json/JSONArray;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->t:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->H3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->G3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->z3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A3()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->s:I

    .line 2
    .line 3
    sget v1, Lj6/j;->c:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 12
    .line 13
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/tools/HibyPayTool;->requestSonyHiresDownMallTrackListPay(Landroid/app/Activity;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget v1, Lj6/j;->d:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 26
    .line 27
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/tools/HibyPayTool;->requestSonyHiresDownMallAlbumPay(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public final B3(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->u:Landroid/app/Dialog;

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
    return-void

    .line 12
    :cond_0
    const-string v0, "\u52a0\u8f7d\u4e2d..."

    .line 13
    .line 14
    invoke-static {p1, v0}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->u:Landroid/app/Dialog;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->u:Landroid/app/Dialog;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final C3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->n:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->d:Landroid/widget/TextView;

    .line 8
    .line 9
    const-string v1, "1\u4e2a\u4e13\u8f91"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->e:Landroid/widget/TextView;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "\u5b9e\u4ed8:\u00a5"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getPrice()F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->g:Landroid/widget/TextView;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->h:Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getArtist()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->i:Landroid/widget/TextView;

    .line 59
    .line 60
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v2, "\u00a5"

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getPrice()F

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->f:Landroid/widget/TextView;

    .line 85
    .line 86
    const-string v1, "\u4e13\u8f91"

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getNormal()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->o:Landroid/widget/ImageView;

    .line 96
    .line 97
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->a:Landroid/widget/ListView;

    .line 101
    .line 102
    const/4 v0, 0x4

    .line 103
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final D3(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->n:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->d:Landroid/widget/TextView;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, "\u9996\u5355\u66f2"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    const-wide/16 v0, 0x0

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-ge v3, v4, :cond_0

    .line 43
    .line 44
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getPrice()F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    float-to-double v4, v4

    .line 55
    add-double/2addr v0, v4

    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->e:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v5, "\u5b9e\u4ed8:\u00a5"

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->f:Landroid/widget/TextView;

    .line 82
    .line 83
    const-string v1, "\u5355\u66f2"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->a:Landroid/widget/ListView;

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;

    .line 94
    .line 95
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final E3()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HibyPayTool;->getSonyDownloadCoupon()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->t:Lorg/json/JSONArray;

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 30
    .line 31
    new-instance v2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v3, "\u5df2\u4f7f\u7528"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v3, "\u4e2a\u4f18\u60e0\u52b5"

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 62
    .line 63
    const-string v2, "\u672a\u4f7f\u7528"

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 69
    .line 70
    iget-object v1, v1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 78
    .line 79
    const-string v2, "\u65e0\u53ef\u7528\u4f18\u60e0\u52b5"

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 85
    .line 86
    iget-object v1, v1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 87
    .line 88
    const/4 v2, 0x4

    .line 89
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    :goto_3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->I3(Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public final F3(Lj6/j;)V
    .locals 5

    .line 1
    new-instance v0, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lj6/j;->b()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    sget v2, Lj6/j;->c:I

    .line 11
    .line 12
    const-string v3, "type"

    .line 13
    .line 14
    const-string v4, "id"

    .line 15
    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    new-instance v1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {p1}, Lj6/j;->a()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v1, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-ge p1, v1, :cond_3

    .line 46
    .line 47
    new-instance v1, Lorg/json/JSONObject;

    .line 48
    .line 49
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 50
    .line 51
    .line 52
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 65
    .line 66
    .line 67
    const-string v2, "T"

    .line 68
    .line 69
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catch_0
    move-exception v1

    .line 77
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-virtual {p1}, Lj6/j;->b()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    sget v2, Lj6/j;->d:I

    .line 88
    .line 89
    if-ne v1, v2, :cond_3

    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 92
    .line 93
    if-nez v1, :cond_2

    .line 94
    .line 95
    invoke-virtual {p1}, Lj6/j;->a()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 100
    .line 101
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 102
    .line 103
    :cond_2
    new-instance p1, Lorg/json/JSONObject;

    .line 104
    .line 105
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 106
    .line 107
    .line 108
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {p1, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 115
    .line 116
    .line 117
    const-string v1, "A"

    .line 118
    .line 119
    invoke-virtual {p1, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :catch_1
    move-exception p1

    .line 127
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    :cond_3
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->getGoodsCoupon(Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;

    .line 139
    .line 140
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final G3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    const-string v1, "\u65e0\u53ef\u7528\u4f18\u60e0\u52b5"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->z3()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final H3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    const-string v1, "\u672a\u4f7f\u7528"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->m:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->z3()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final I3(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_a

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/CouponBean;->getType()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "A"

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const-string v3, "\u5b9e\u4ed8:\u00a5"

    .line 33
    .line 34
    const/high16 v4, 0x42c80000    # 100.0f

    .line 35
    .line 36
    if-nez v2, :cond_8

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/CouponBean;->getAlbumId()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/CouponBean;->getType()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const-string v5, "T"

    .line 59
    .line 60
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/CouponBean;->getMusicId()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_a

    .line 75
    .line 76
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 77
    .line 78
    if-nez v1, :cond_3

    .line 79
    .line 80
    new-instance v1, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 86
    .line 87
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->v:Lj6/j;

    .line 88
    .line 89
    invoke-virtual {v2}, Lj6/j;->a()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 96
    .line 97
    .line 98
    :cond_3
    const/4 v1, 0x0

    .line 99
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-ge v1, v2, :cond_4

    .line 106
    .line 107
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getPrice()F

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-virtual {v2, v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->setDiscountprice(F)V

    .line 120
    .line 121
    .line 122
    add-int/lit8 v1, v1, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    const/4 v1, 0x0

    .line 126
    const/4 v2, 0x0

    .line 127
    :goto_1
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    if-ge v2, v5, :cond_7

    .line 134
    .line 135
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 136
    .line 137
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    check-cast v5, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 142
    .line 143
    const/4 v6, 0x0

    .line 144
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    if-ge v6, v7, :cond_6

    .line 149
    .line 150
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    check-cast v7, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 155
    .line 156
    invoke-virtual {v7}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getChildPost()I

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-ne v8, v2, :cond_5

    .line 161
    .line 162
    invoke-virtual {v7}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    invoke-virtual {v8}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    invoke-virtual {v5, v8}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->setCouponId(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getPrice()F

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    invoke-virtual {v7}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {v7}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    int-to-float v7, v7

    .line 186
    mul-float v8, v8, v7

    .line 187
    .line 188
    div-float/2addr v8, v4

    .line 189
    invoke-virtual {v5, v8}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->setDiscountprice(F)V

    .line 190
    .line 191
    .line 192
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 193
    .line 194
    invoke-interface {v7, v2, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_6
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getDiscountprice()F

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    add-float/2addr v1, v5

    .line 205
    add-int/lit8 v2, v2, 0x1

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->e:Landroid/widget/TextView;

    .line 209
    .line 210
    new-instance v0, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;

    .line 229
    .line 230
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_4

    .line 234
    .line 235
    :cond_8
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 236
    .line 237
    if-nez p1, :cond_9

    .line 238
    .line 239
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->v:Lj6/j;

    .line 240
    .line 241
    invoke-virtual {p1}, Lj6/j;->a()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 246
    .line 247
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 248
    .line 249
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 250
    .line 251
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->setDiscount(I)V

    .line 260
    .line 261
    .line 262
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 263
    .line 264
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getPrice()F

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    int-to-float v2, v2

    .line 277
    mul-float v0, v0, v2

    .line 278
    .line 279
    div-float/2addr v0, v4

    .line 280
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->setDiscountPrice(F)V

    .line 281
    .line 282
    .line 283
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 284
    .line 285
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->setCouponId(I)V

    .line 294
    .line 295
    .line 296
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->e:Landroid/widget/TextView;

    .line 297
    .line 298
    new-instance v0, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 307
    .line 308
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getPrice()F

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-virtual {v3}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    int-to-float v3, v3

    .line 321
    mul-float v2, v2, v3

    .line 322
    .line 323
    div-float/2addr v2, v4

    .line 324
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 332
    .line 333
    .line 334
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->i:Landroid/widget/TextView;

    .line 335
    .line 336
    new-instance v0, Ljava/lang/StringBuilder;

    .line 337
    .line 338
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 339
    .line 340
    .line 341
    const-string v2, "\u00a5"

    .line 342
    .line 343
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 347
    .line 348
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getPrice()F

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    int-to-float v1, v1

    .line 361
    mul-float v2, v2, v1

    .line 362
    .line 363
    div-float/2addr v2, v4

    .line 364
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 372
    .line 373
    .line 374
    :cond_a
    :goto_4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const v0, 0x7f0a011d

    .line 13
    .line 14
    .line 15
    if-eq p1, v0, :cond_3

    .line 16
    .line 17
    const v0, 0x7f0a0214

    .line 18
    .line 19
    .line 20
    if-eq p1, v0, :cond_2

    .line 21
    .line 22
    const v0, 0x7f0a03e9

    .line 23
    .line 24
    .line 25
    if-eq p1, v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    new-instance p1, Landroid/content/Intent;

    .line 33
    .line 34
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 35
    .line 36
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, Lj6/j;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->t:Lorg/json/JSONArray;

    .line 49
    .line 50
    sget v2, Lj6/j;->e:I

    .line 51
    .line 52
    invoke-direct {v0, v1, v2}, Lj6/j;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->A3()V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->k:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->initView()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->initListener()V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/HibyPayTool;->setSonyDownloadCoupon(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->registerEventBus()V

    .line 24
    .line 25
    .line 26
    const p1, 0x7f0a01ec

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/PayResultEvent;)V
    .locals 4
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->isSonyPlus()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->paySuccess()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {p0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->B3(Landroid/content/Context;)V

    .line 15
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;

    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 16
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onEvent(Lj6/j;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj6/j;->b()I

    move-result v0

    sget v1, Lj6/j;->c:I

    if-ne v0, v1, :cond_0

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->v:Lj6/j;

    .line 3
    invoke-virtual {p1}, Lj6/j;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->q:Ljava/util/List;

    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->D3(Ljava/util/List;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lj6/j;->b()I

    move-result v0

    sget v1, Lj6/j;->d:I

    if-ne v0, v1, :cond_1

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->v:Lj6/j;

    .line 7
    invoke-virtual {p1}, Lj6/j;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->r:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->C3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V

    .line 9
    :goto_0
    invoke-virtual {p1}, Lj6/j;->b()I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->s:I

    .line 10
    invoke-virtual {p0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->B3(Landroid/content/Context;)V

    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->F3(Lj6/j;)V

    .line 12
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->E3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$c;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final z3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->u:Landroid/app/Dialog;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->u:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->u:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method
