.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0003\u00a2\u0006\u0004\u0008\u0003\u0010\u0002\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "",
        "ActivityIndicatorStatesPreview",
        "(Lz0/n;I)V",
        "ActivityIndicatorInBarButtonItemPreview",
        "LV0/y;",
        "PreviewBackgroundLight",
        "J",
        "PreviewBackgroundMuted",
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
.field private static final PreviewBackgroundLight:J

.field private static final PreviewBackgroundMuted:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide v0, 0xfff0f0f0L

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    sput-wide v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->PreviewBackgroundLight:J

    .line 11
    .line 12
    const-wide v0, 0xfff5f5f5L

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, LF3/m;->e(J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    sput-wide v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->PreviewBackgroundMuted:J

    .line 22
    .line 23
    return-void
.end method

.method private static final ActivityIndicatorInBarButtonItemPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x708ca19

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
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;->getLambda$-751192099$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/i;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/i;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final ActivityIndicatorInBarButtonItemPreview$lambda$1(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->ActivityIndicatorInBarButtonItemPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final ActivityIndicatorStatesPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x729474c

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
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;->getLambda$-447410936$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/android/music/player2/u;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lcom/apple/android/music/player2/u;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final ActivityIndicatorStatesPreview$lambda$0(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->ActivityIndicatorStatesPreview(Lz0/n;I)V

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
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->ActivityIndicatorStatesPreview$lambda$0(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getPreviewBackgroundLight$p()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->PreviewBackgroundLight:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic access$getPreviewBackgroundMuted$p()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->PreviewBackgroundMuted:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic b(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->ActivityIndicatorInBarButtonItemPreview$lambda$1(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
