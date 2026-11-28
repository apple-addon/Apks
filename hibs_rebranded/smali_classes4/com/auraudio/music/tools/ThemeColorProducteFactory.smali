.class public Lcom/auraudio/music/tools/ThemeColorProducteFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static Tag:Ljava/lang/String; = "ThemeColorProducteFactory"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(ILandroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setRoundColor(ILandroid/widget/RelativeLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheMostOfColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Ljava/util/List;)LO0/b$e;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->getMaxColor(Ljava/util/List;)LO0/b$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->Tag:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getMaxColor(Ljava/util/List;)LO0/b$e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LO0/b$e;",
            ">;)",
            "LO0/b$e;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    if-ge v0, v3, :cond_1

    .line 9
    .line 10
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    check-cast v3, LO0/b$e;

    .line 15
    .line 16
    invoke-virtual {v3}, LO0/b$e;->d()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-le v3, v1, :cond_0

    .line 21
    .line 22
    move v2, v0

    .line 23
    move v1, v3

    .line 24
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-lez v0, :cond_2

    .line 32
    .line 33
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, LO0/b$e;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_2
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method private static setRoundColor(ILandroid/widget/RelativeLayout;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 10
    .line 11
    const/high16 v1, 0x40a00000    # 5.0f

    .line 12
    .line 13
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    int-to-float p0, p0

    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    new-array v1, v1, [F

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    aput v2, v1, v3

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    aput v2, v1, v3

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    aput v2, v1, v3

    .line 31
    .line 32
    const/4 v3, 0x3

    .line 33
    aput v2, v1, v3

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    aput p0, v1, v2

    .line 37
    .line 38
    const/4 v2, 0x5

    .line 39
    aput p0, v1, v2

    .line 40
    .line 41
    const/4 v2, 0x6

    .line 42
    aput p0, v1, v2

    .line 43
    .line 44
    const/4 v2, 0x7

    .line 45
    aput p0, v1, v2

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private static setTheMostOfColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V
    .locals 1

    .line 1
    new-instance v0, LO0/b$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO0/b$b;-><init>(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    const/16 p0, 0x10

    .line 7
    .line 8
    invoke-virtual {v0, p0}, LO0/b$b;->i(I)LO0/b$b;

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$2;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/ThemeColorProducteFactory$2;-><init>(Landroid/widget/RelativeLayout;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, LO0/b$b;->g(LO0/b$d;)Landroid/os/AsyncTask;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V
    .locals 2

    .line 1
    invoke-static {p0}, LO0/b;->b(Landroid/graphics/Bitmap;)LO0/b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;

    .line 6
    .line 7
    invoke-direct {v1, p1, p0}, Lcom/auraudio/music/tools/ThemeColorProducteFactory$1;-><init>(Landroid/widget/RelativeLayout;Landroid/graphics/Bitmap;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LO0/b$b;->g(LO0/b$d;)Landroid/os/AsyncTask;

    .line 11
    .line 12
    .line 13
    return-void
.end method
