.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u000f\u0010\u0008\u001a\u00020\u0007H\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;",
        "pageInfo",
        "Ljava/util/Stack;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "viewStack",
        "makeTestNavView",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "",
        "ViewNavigationPreview",
        "(Lz0/n;I)V",
        "",
        "TAG",
        "Ljava/lang/String;",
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


# static fields
.field private static final TAG:Ljava/lang/String; = "UIKitViewFactory"


# direct methods
.method private static final ViewNavigationPreview(Lz0/n;I)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, 0x23e631c7

    .line 3
    .line 4
    .line 5
    invoke-interface {p0, v1}, Lz0/n;->i(I)Lz0/q;

    .line 6
    .line 7
    .line 8
    move-result-object v10

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_1
    :goto_0
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 28
    .line 29
    if-ne p0, v1, :cond_2

    .line 30
    .line 31
    sget-object p0, Lz0/V;->a:Lz0/S;

    .line 32
    .line 33
    invoke-virtual {v10}, Lz0/q;->p()Lei/e;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0, v10}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :cond_2
    move-object v4, p0

    .line 42
    check-cast v4, LNj/G;

    .line 43
    .line 44
    sget-object p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 45
    .line 46
    invoke-virtual {v10, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    move-object v3, p0

    .line 51
    check-cast v3, Landroid/content/Context;

    .line 52
    .line 53
    const p0, 0x6e3c21fe

    .line 54
    .line 55
    .line 56
    invoke-virtual {v10, p0}, Lz0/q;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-ne v2, v1, :cond_3

    .line 64
    .line 65
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v10, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    move-object v8, v2

    .line 75
    check-cast v8, Lz0/t0;

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    invoke-static {p0, v10, v9}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-ne v2, v1, :cond_4

    .line 83
    .line 84
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;

    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    invoke-static {v5}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    new-instance v6, Ljava/lang/ref/WeakReference;

    .line 92
    .line 93
    invoke-direct {v6, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v6}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    new-instance v7, Lcom/apple/mediaservices/amskit/bag/BagStub;

    .line 101
    .line 102
    invoke-direct {v7}, Lcom/apple/mediaservices/amskit/bag/BagStub;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;-><init>(Landroid/content/Context;LNj/G;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;

    .line 112
    .line 113
    invoke-static {p0, v10, v9}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, v1, :cond_5

    .line 118
    .line 119
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 120
    .line 121
    invoke-virtual {v2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;->makeView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    const-string v1, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView"

    .line 126
    .line 127
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 131
    .line 132
    invoke-virtual {v10, p0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 136
    .line 137
    invoke-virtual {v10, v9}, Lz0/q;->Y(Z)V

    .line 138
    .line 139
    .line 140
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;

    .line 141
    .line 142
    invoke-direct {v1, v2, p0, v4, v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$ViewNavigationPreview$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LNj/G;Lz0/t0;)V

    .line 143
    .line 144
    .line 145
    const p0, 0x53efaa83

    .line 146
    .line 147
    .line 148
    invoke-static {p0, v0, v1, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    const/4 v7, 0x0

    .line 153
    const/4 v8, 0x0

    .line 154
    const/4 v2, 0x0

    .line 155
    const/4 v3, 0x0

    .line 156
    const/4 v4, 0x0

    .line 157
    const/4 v5, 0x0

    .line 158
    const/4 v6, 0x0

    .line 159
    const/high16 v11, 0xc00000

    .line 160
    .line 161
    const/16 v12, 0x7f

    .line 162
    .line 163
    invoke-static/range {v2 .. v12}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 164
    .line 165
    .line 166
    :goto_1
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    if-eqz p0, :cond_6

    .line 171
    .line 172
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/controls/k;

    .line 173
    .line 174
    invoke-direct {v1, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/k;-><init>(II)V

    .line 175
    .line 176
    .line 177
    iput-object v1, p0, Lz0/S0;->d:Loi/p;

    .line 178
    .line 179
    :cond_6
    return-void
.end method

.method private static final ViewNavigationPreview$lambda$3(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;->ViewNavigationPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;->ViewNavigationPreview$lambda$3(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeTestNavView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt;->makeTestNavView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final makeTestNavView(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;",
            "Ljava/util/Stack<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
