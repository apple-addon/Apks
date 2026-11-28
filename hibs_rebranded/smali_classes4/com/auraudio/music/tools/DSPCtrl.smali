.class public Lcom/auraudio/music/tools/DSPCtrl;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static volatile instance:Lcom/auraudio/music/tools/DSPCtrl;

.field private static mMenuViewClickLisenter:Lt5/c;


# instance fields
.field public allViewlintener:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LO6/w;",
            ">;>;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl;->allViewlintener:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/DSPCtrl;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/DSPCtrl;->instance:Lcom/auraudio/music/tools/DSPCtrl;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/DSPCtrl;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/DSPCtrl;->instance:Lcom/auraudio/music/tools/DSPCtrl;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/DSPCtrl;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/DSPCtrl;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/DSPCtrl;->instance:Lcom/auraudio/music/tools/DSPCtrl;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/DSPCtrl;->instance:Lcom/auraudio/music/tools/DSPCtrl;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getViewType(Ljava/lang/String;)I
    .locals 3

    .line 1
    const-string v0, "Button"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/16 p0, 0x65

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    const-string v0, "Static"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/16 v2, 0x6d

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    return v2

    .line 23
    :cond_1
    const-string v1, "HScroll"

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    const/16 p0, 0x69

    .line 32
    .line 33
    return p0

    .line 34
    :cond_2
    const-string v1, "VScroll"

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const/16 p0, 0x6a

    .line 43
    .line 44
    return p0

    .line 45
    :cond_3
    const-string v1, "SeekbarL"

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    const/16 p0, 0x6b

    .line 54
    .line 55
    return p0

    .line 56
    :cond_4
    const-string v1, "button2"

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_5

    .line 63
    .line 64
    const/16 p0, 0x66

    .line 65
    .line 66
    return p0

    .line 67
    :cond_5
    const-string v1, "Spinner"

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_6

    .line 74
    .line 75
    const/16 p0, 0x6c

    .line 76
    .line 77
    return p0

    .line 78
    :cond_6
    const-string v1, "TextEdit"

    .line 79
    .line 80
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_7

    .line 85
    .line 86
    const/16 p0, 0x68

    .line 87
    .line 88
    return p0

    .line 89
    :cond_7
    const-string v1, "CheckBox"

    .line 90
    .line 91
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_8

    .line 96
    .line 97
    const/16 p0, 0x67

    .line 98
    .line 99
    return p0

    .line 100
    :cond_8
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_9

    .line 105
    .line 106
    return v2

    .line 107
    :cond_9
    const-string v0, "Self"

    .line 108
    .line 109
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_a

    .line 114
    .line 115
    const/16 p0, 0x6e

    .line 116
    .line 117
    return p0

    .line 118
    :cond_a
    const-string v0, "ListBox"

    .line 119
    .line 120
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_b

    .line 125
    .line 126
    const/16 p0, 0x6f

    .line 127
    .line 128
    return p0

    .line 129
    :cond_b
    const-string v0, "FileSelBox"

    .line 130
    .line 131
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_c

    .line 136
    .line 137
    const/16 p0, 0x70

    .line 138
    .line 139
    return p0

    .line 140
    :cond_c
    const-string v0, "Menu"

    .line 141
    .line 142
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_d

    .line 147
    .line 148
    const/16 p0, 0x71

    .line 149
    .line 150
    return p0

    .line 151
    :cond_d
    const-string v0, "Radiobutton_list"

    .line 152
    .line 153
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_e

    .line 158
    .line 159
    const/16 p0, 0x72

    .line 160
    .line 161
    return p0

    .line 162
    :cond_e
    const/4 p0, -0x1

    .line 163
    return p0
.end method

.method private resetLinkValue()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl;->allViewlintener:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, LO6/w;

    .line 38
    .line 39
    invoke-virtual {v2}, LO6/w;->g()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
.end method


# virtual methods
.method public addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl;->allViewlintener:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/tools/DSPCtrl;->allViewlintener:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public creatView(ILE4/b;Landroid/content/Context;LP6/A;Z)Landroid/view/View;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    move/from16 v10, p1

    move-object/from16 v11, p4

    .line 2
    new-instance v1, Ljava/lang/ref/WeakReference;

    move-object/from16 v2, p3

    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    iput-object v1, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    .line 3
    invoke-static/range {p3 .. p3}, LP6/w;->f(Landroid/content/Context;)Landroid/widget/RelativeLayout;

    move-result-object v12

    .line 4
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v13, -0x2

    invoke-direct {v1, v2, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v12, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    const v14, 0x7f0603d1

    invoke-virtual {v1, v12, v14}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    if-nez p2, :cond_0

    return-object v12

    .line 6
    :cond_0
    invoke-virtual/range {p2 .. p2}, LE4/b;->a()Ljava/util/List;

    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    if-nez v2, :cond_1

    return-object v12

    .line 8
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_0
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LE4/a;

    .line 9
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "this"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 10
    iget-object v1, v11, LP6/A;->f:Landroid/widget/TextView;

    invoke-virtual {v9}, LE4/a;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v9}, LE4/a;->f()I

    move-result v3

    invoke-static {v2, v3}, Lcom/auraudio/music/tools/DspManagerUtils;->getCurrentXSize(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, v2, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 12
    invoke-virtual {v12, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 13
    invoke-virtual/range {p4 .. p4}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v2

    const/16 v3, 0x11

    .line 15
    invoke-virtual {v1, v3}, Landroid/view/Window;->setGravity(I)V

    .line 16
    iget-object v3, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v9}, LE4/a;->a()I

    move-result v4

    invoke-static {v3, v4}, Lcom/auraudio/music/tools/DspManagerUtils;->getCurrentYSize(Landroid/content/Context;I)I

    move-result v3

    iget-object v4, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    const/high16 v5, 0x42200000    # 40.0f

    invoke-static {v4, v5}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    move-result v4

    add-int/2addr v3, v4

    add-int/lit8 v3, v3, 0x64

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 17
    iget-object v3, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v9}, LE4/a;->f()I

    move-result v4

    invoke-static {v3, v4}, Lcom/auraudio/music/tools/DspManagerUtils;->getCurrentXSize(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 18
    invoke-virtual {v1, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    goto :goto_0

    .line 19
    :cond_2
    new-instance v8, Landroid/widget/RelativeLayout$LayoutParams;

    iget-object v1, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v9}, LE4/a;->f()I

    move-result v2

    invoke-static {v1, v2}, Lcom/auraudio/music/tools/DspManagerUtils;->getCurrentXSize(Landroid/content/Context;I)I

    move-result v1

    invoke-direct {v8, v1, v13}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    .line 20
    iget-object v1, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    move-object v2, v9

    check-cast v2, LE4/k;

    invoke-virtual {v2}, LE4/k;->p()I

    move-result v3

    invoke-static {v1, v3}, Lcom/auraudio/music/tools/DspManagerUtils;->getCurrentYSize(Landroid/content/Context;I)I

    move-result v1

    iput v1, v8, Landroid/widget/RelativeLayout$LayoutParams;->topMargin:I

    .line 21
    iget-object v1, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v2}, LE4/k;->o()I

    move-result v3

    invoke-static {v1, v3}, Lcom/auraudio/music/tools/DspManagerUtils;->getCurrentXSize(Landroid/content/Context;I)I

    move-result v1

    iput v1, v8, Landroid/widget/RelativeLayout$LayoutParams;->leftMargin:I

    .line 22
    invoke-virtual {v2}, LE4/k;->e()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/tools/DSPCtrl;->getViewType(Ljava/lang/String;)I

    move-result v1

    .line 23
    const-string v2, ""

    const/4 v3, 0x0

    packed-switch v1, :pswitch_data_0

    :pswitch_0
    goto :goto_2

    .line 24
    :pswitch_1
    new-instance v1, LO6/t;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2, v9, v10}, LO6/t;-><init>(Landroid/content/Context;LE4/a;I)V

    .line 25
    invoke-virtual {v1}, LO6/t;->k()Landroid/view/View;

    move-result-object v2

    .line 26
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v3

    invoke-virtual {v3, v2, v14}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 27
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    :goto_1
    move-object v14, v8

    goto/16 :goto_6

    .line 28
    :pswitch_2
    new-instance v1, LO6/k;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2, v9}, LO6/k;-><init>(Landroid/content/Context;LE4/a;)V

    .line 29
    sget-object v2, Lcom/auraudio/music/tools/DSPCtrl;->mMenuViewClickLisenter:Lt5/c;

    invoke-virtual {v1, v2}, LO6/k;->z(Lt5/c;)V

    .line 30
    invoke-virtual {v1}, LO6/k;->q()Landroid/view/View;

    move-result-object v2

    .line 31
    iget-object v3, v11, LP6/A;->f:Landroid/widget/TextView;

    const/high16 v4, 0x41800000    # 16.0f

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 32
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto :goto_1

    :pswitch_3
    if-nez p5, :cond_3

    .line 33
    new-instance v1, LO6/j;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2, v9, v10}, LO6/j;-><init>(Landroid/content/Context;LE4/a;I)V

    .line 34
    invoke-virtual {v1}, LO6/j;->l()Landroid/view/View;

    move-result-object v2

    const/16 v3, 0x9a

    .line 35
    invoke-virtual {v2, v3}, Landroid/view/View;->setId(I)V

    .line 36
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    .line 37
    new-instance v3, Lcom/auraudio/music/tools/DSPCtrl$2;

    invoke-direct {v3, v0, v1}, Lcom/auraudio/music/tools/DSPCtrl$2;-><init>(Lcom/auraudio/music/tools/DSPCtrl;LO6/j;)V

    invoke-virtual {v11, v3}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    goto :goto_1

    :cond_3
    :goto_2
    const/4 v2, 0x0

    goto :goto_1

    .line 38
    :pswitch_4
    new-instance v1, LO6/g;

    iget-object v4, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-direct {v1, v4}, LO6/g;-><init>(Landroid/content/Context;)V

    .line 39
    invoke-virtual {v1}, LO6/g;->k()Landroid/widget/TextView;

    move-result-object v4

    .line 40
    invoke-virtual {v9}, LE4/a;->d()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, LO6/g;->m(Ljava/lang/String;)V

    .line 41
    sget-object v5, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 42
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v5

    const v6, 0x7f0603e2

    invoke-virtual {v5, v4, v6}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 43
    sget-object v5, Lcom/auraudio/music/tools/DspManagerUtils;->links:Ljava/util/Map;

    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 44
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_a

    .line 45
    const-string v6, ","

    invoke-virtual {v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v5

    .line 46
    aget-object v3, v5, v3

    .line 47
    array-length v6, v5

    const/4 v7, 0x2

    if-ne v6, v7, :cond_b

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_b

    .line 48
    array-length v6, v5

    add-int/lit8 v6, v6, -0x1

    aget-object v5, v5, v6

    .line 49
    const-string v6, "float"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    .line 50
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    move-result-object v5

    invoke-virtual {v5, v10, v3}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoFloat(ILjava/lang/String;)F

    move-result v3

    const/high16 v5, -0x3e600000    # -20.0f

    cmpg-float v6, v3, v5

    if-gez v6, :cond_4

    const/high16 v3, -0x3e600000    # -20.0f

    :cond_4
    const/high16 v5, 0x447a0000    # 1000.0f

    mul-float v3, v3, v5

    .line 51
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v3, v5

    .line 52
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_3

    .line 53
    :cond_5
    const-string v6, "int32"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    .line 54
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    move-result-object v5

    invoke-virtual {v5, v10, v3}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    move-result v3

    const/16 v5, -0x14

    if-ge v3, v5, :cond_6

    const/16 v3, -0x14

    .line 55
    :cond_6
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_3

    .line 56
    :cond_7
    const-string v6, "double"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    .line 57
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    move-result-object v5

    invoke-virtual {v5, v10, v3}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoDouble(ILjava/lang/String;)D

    move-result-wide v5

    const-wide/high16 v16, -0x3fcc000000000000L    # -20.0

    cmpg-double v3, v5, v16

    if-gez v3, :cond_8

    move-wide/from16 v5, v16

    :cond_8
    const-wide v16, 0x408f400000000000L    # 1000.0

    mul-double v5, v5, v16

    .line 58
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    move-result-wide v5

    const-wide/16 v16, 0x3e8

    div-long v5, v5, v16

    long-to-double v5, v5

    .line 59
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 60
    :cond_9
    :goto_3
    invoke-virtual {v1, v2}, LO6/g;->l(Ljava/lang/String;)V

    goto :goto_4

    .line 61
    :cond_a
    invoke-virtual {v9}, LE4/a;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LO6/g;->l(Ljava/lang/String;)V

    .line 62
    :cond_b
    :goto_4
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    .line 63
    iput v13, v8, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    move-object v2, v4

    goto/16 :goto_1

    .line 64
    :pswitch_5
    move-object v1, v9

    check-cast v1, LE4/f;

    invoke-virtual {v1}, LE4/f;->y()Ljava/util/List;

    move-result-object v1

    .line 65
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    .line 66
    :goto_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_c

    .line 67
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    .line 68
    :cond_c
    new-instance v1, LO6/f;

    iget-object v3, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-direct {v1, v3, v2, v9, v10}, LO6/f;-><init>(Landroid/content/Context;[Ljava/lang/String;LE4/a;I)V

    .line 69
    invoke-virtual {v1}, LO6/f;->l()Landroid/widget/Spinner;

    move-result-object v2

    .line 70
    iput v13, v8, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 71
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto/16 :goto_1

    .line 72
    :pswitch_6
    new-instance v7, LO6/e;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    move-object v1, v9

    check-cast v1, LE4/j;

    invoke-virtual {v1}, LE4/j;->z()F

    move-result v5

    invoke-virtual {v1}, LE4/j;->y()F

    move-result v6

    invoke-virtual {v1}, LE4/j;->A()F

    move-result v16

    const-string v3, "shot"

    const-string v4, "long"

    move-object v1, v7

    move-object/from16 p2, v7

    move-object v7, v9

    move-object v14, v8

    move/from16 v8, p1

    move-object/from16 v17, v9

    move/from16 v9, v16

    invoke-direct/range {v1 .. v9}, LO6/e;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;FFLE4/a;IF)V

    .line 73
    invoke-virtual/range {p2 .. p2}, LO6/e;->l()Landroid/view/View;

    move-result-object v2

    .line 74
    invoke-virtual/range {v17 .. v17}, LE4/a;->c()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v3, p2

    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto/16 :goto_6

    :pswitch_7
    move-object v14, v8

    move-object/from16 v17, v9

    .line 75
    new-instance v8, LO6/e;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    move-object v1, v9

    check-cast v1, LE4/j;

    invoke-virtual {v1}, LE4/j;->z()F

    move-result v4

    invoke-virtual {v1}, LE4/j;->y()F

    move-result v5

    invoke-virtual {v1}, LE4/j;->A()F

    move-result v7

    move-object v1, v8

    move-object v3, v9

    move/from16 v6, p1

    invoke-direct/range {v1 .. v7}, LO6/e;-><init>(Landroid/content/Context;LE4/a;FFIF)V

    .line 76
    invoke-virtual {v8}, LO6/e;->m()Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    move-result-object v2

    .line 77
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v8}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto/16 :goto_6

    :pswitch_8
    move-object v14, v8

    .line 78
    new-instance v8, LO6/e;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    move-object v1, v9

    check-cast v1, LE4/j;

    invoke-virtual {v1}, LE4/j;->z()F

    move-result v3

    invoke-virtual {v1}, LE4/j;->y()F

    move-result v4

    invoke-virtual {v1}, LE4/j;->A()F

    move-result v7

    move-object v1, v8

    move-object v5, v9

    move/from16 v6, p1

    invoke-direct/range {v1 .. v7}, LO6/e;-><init>(Landroid/content/Context;FFLE4/a;IF)V

    .line 79
    invoke-virtual {v8}, LO6/e;->k()Landroid/widget/SeekBar;

    move-result-object v2

    .line 80
    iput v13, v14, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 81
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v8}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto/16 :goto_6

    :pswitch_9
    move-object v14, v8

    .line 82
    new-instance v1, LO6/d;

    iget-object v3, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-direct {v1, v3, v2, v9, v10}, LO6/d;-><init>(Landroid/content/Context;Ljava/lang/String;LE4/a;I)V

    .line 83
    invoke-virtual {v1}, LO6/d;->l()Landroid/widget/EditText;

    move-result-object v2

    .line 84
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto :goto_6

    :pswitch_a
    move-object v14, v8

    .line 85
    new-instance v1, LO6/c;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2, v9, v10}, LO6/c;-><init>(Landroid/content/Context;LE4/a;I)V

    .line 86
    invoke-virtual {v9}, LE4/a;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LO6/c;->m(Ljava/lang/String;)V

    .line 87
    invoke-virtual {v1}, LO6/c;->l()Landroid/widget/CheckBox;

    move-result-object v2

    .line 88
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    .line 89
    iput v13, v14, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    goto :goto_6

    :pswitch_b
    move-object v14, v8

    .line 90
    new-instance v7, LO6/b;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    const-string v4, "enable"

    const-string v5, "disable"

    move-object v1, v7

    move-object v3, v9

    move/from16 v6, p1

    invoke-direct/range {v1 .. v6}, LO6/b;-><init>(Landroid/content/Context;LE4/a;Ljava/lang/String;Ljava/lang/String;I)V

    .line 91
    invoke-virtual {v7}, LO6/b;->n()Landroid/widget/Button;

    move-result-object v2

    .line 92
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v7}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    goto :goto_6

    :pswitch_c
    move-object v14, v8

    .line 93
    new-instance v7, LO6/b;

    iget-object v2, v0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    invoke-virtual {v9}, LE4/a;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v6, Lcom/auraudio/music/tools/DSPCtrl$1;

    invoke-direct {v6, v0, v11}, Lcom/auraudio/music/tools/DSPCtrl$1;-><init>(Lcom/auraudio/music/tools/DSPCtrl;LP6/A;)V

    move-object v1, v7

    move-object v4, v9

    move/from16 v5, p1

    invoke-direct/range {v1 .. v6}, LO6/b;-><init>(Landroid/content/Context;Ljava/lang/String;LE4/a;ILO6/b$b;)V

    .line 94
    invoke-virtual {v9}, LE4/a;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v7}, Lcom/auraudio/music/tools/DSPCtrl;->addViewValueChangeInterface(Ljava/lang/String;LO6/w;)V

    .line 95
    invoke-virtual {v7}, LO6/b;->n()Landroid/widget/Button;

    move-result-object v2

    :goto_6
    if-eqz v2, :cond_d

    .line 96
    invoke-virtual {v12, v2, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_d
    const v14, 0x7f0603d1

    goto/16 :goto_0

    .line 97
    :cond_e
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/tools/DSPCtrl;->resetLinkValue()V

    return-object v12

    :pswitch_data_0
    .packed-switch 0x65
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public getAllViewlintener()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LO6/w;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl;->allViewlintener:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public onActivityDestroy()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl;->mContext:Landroid/content/Context;

    .line 3
    .line 4
    sput-object v0, Lcom/auraudio/music/tools/DSPCtrl;->instance:Lcom/auraudio/music/tools/DSPCtrl;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl;->allViewlintener:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, LO6/w;

    .line 43
    .line 44
    invoke-virtual {v2}, LO6/w;->a()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-void
.end method

.method public setMenuViewClickLisenter(Lt5/c;)V
    .locals 0

    .line 1
    sput-object p1, Lcom/auraudio/music/tools/DSPCtrl;->mMenuViewClickLisenter:Lt5/c;

    .line 2
    .line 3
    return-void
.end method
