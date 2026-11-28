.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "",
        "UIKitErrorViewPreview",
        "(Lz0/n;I)V",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final UIKitErrorViewPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x17856f3

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 27
    .line 28
    if-ne p0, v0, :cond_2

    .line 29
    .line 30
    sget-object p0, Lz0/V;->a:Lz0/S;

    .line 31
    .line 32
    invoke-virtual {v9}, Lz0/q;->p()Lei/e;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0, v9}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :cond_2
    move-object v3, p0

    .line 41
    check-cast v3, LNj/G;

    .line 42
    .line 43
    sget-object p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 44
    .line 45
    invoke-virtual {v9, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    move-object v2, p0

    .line 50
    check-cast v2, Landroid/content/Context;

    .line 51
    .line 52
    const p0, 0x6e3c21fe

    .line 53
    .line 54
    .line 55
    invoke-virtual {v9, p0}, Lz0/q;->P(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-ne p0, v0, :cond_3

    .line 63
    .line 64
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;

    .line 65
    .line 66
    const/4 p0, 0x0

    .line 67
    invoke-static {p0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 72
    .line 73
    invoke-direct {p0, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    new-instance v6, Lcom/apple/mediaservices/amskit/bag/BagStub;

    .line 81
    .line 82
    invoke-direct {v6}, Lcom/apple/mediaservices/amskit/bag/BagStub;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;-><init>(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 89
    .line 90
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;->empty()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const-string v2, "title"

    .line 97
    .line 98
    invoke-virtual {v1, p0, v0, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->makeErrorView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    const-string v0, "message"

    .line 103
    .line 104
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;->setMessage(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    const-string v0, "Retry"

    .line 108
    .line 109
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;->setButtonTitle(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v0, LN5/S;

    .line 113
    .line 114
    const/16 v1, 0xa

    .line 115
    .line 116
    invoke-direct {v0, p0, v1}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;->setButtonAction(Loi/a;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v9, p0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;

    .line 126
    .line 127
    const/4 v0, 0x0

    .line 128
    invoke-virtual {v9, v0}, Lz0/q;->Y(Z)V

    .line 129
    .line 130
    .line 131
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt$UIKitErrorViewPreview$1;

    .line 132
    .line 133
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt$UIKitErrorViewPreview$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;)V

    .line 134
    .line 135
    .line 136
    const p0, 0x1ed020c9

    .line 137
    .line 138
    .line 139
    const/4 v1, 0x1

    .line 140
    invoke-static {p0, v1, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    const/4 v6, 0x0

    .line 145
    const/4 v7, 0x0

    .line 146
    const/4 v1, 0x0

    .line 147
    const/4 v2, 0x0

    .line 148
    const/4 v3, 0x0

    .line 149
    const/4 v4, 0x0

    .line 150
    const/4 v5, 0x0

    .line 151
    const/high16 v10, 0xc00000

    .line 152
    .line 153
    const/16 v11, 0x7f

    .line 154
    .line 155
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 156
    .line 157
    .line 158
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-eqz p0, :cond_4

    .line 163
    .line 164
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/s;

    .line 165
    .line 166
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/s;-><init>(I)V

    .line 167
    .line 168
    .line 169
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 170
    .line 171
    :cond_4
    return-void
.end method

.method private static final UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0(Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;)Lkotlin/Unit;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " - button pressed"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;->setMessage(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method

.method private static final UIKitErrorViewPreview$lambda$3(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt;->UIKitErrorViewPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt;->UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0(Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorViewKt;->UIKitErrorViewPreview$lambda$3(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
