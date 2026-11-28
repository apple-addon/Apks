.class public Lcom/auraudio/music/ui/widgets/SettingItem;
.super Landroid/widget/RelativeLayout;
.source "SourceFile"


# static fields
.field public static final g:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/TextView;

.field public e:Lcom/kyleduo/switchbutton/SwitchButton;

.field public f:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/ui/widgets/SettingItem;->g:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 20
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->f:Landroid/content/Context;

    .line 22
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->a(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Recycle"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->f:Landroid/content/Context;

    .line 6
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->a(Landroid/content/Context;)V

    .line 7
    sget-object v0, Lcom/auraudio/music/R$styleable;->Setting_item:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x3

    .line 8
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p2

    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    const v1, 0x7f0603e2

    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    :cond_0
    const/4 p2, 0x2

    .line 11
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    invoke-virtual {v1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 13
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    const v3, 0x7f0603e7

    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 14
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 15
    :cond_1
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz p2, :cond_2

    .line 16
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->c:Landroid/widget/ImageView;

    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    const/4 p2, 0x1

    .line 17
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 18
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->d:Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->d:Landroid/widget/TextView;

    const v0, 0x7f0603e3

    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    :cond_3
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->f:Landroid/content/Context;

    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->a(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const v0, 0x7f0d0272

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const v0, 0x7f0d0271

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :goto_0
    const v0, 0x7f0a07af

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/widget/TextView;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    .line 41
    .line 42
    const v0, 0x7f0a07ad

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/ImageView;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    .line 52
    .line 53
    const v0, 0x7f0a07ab

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/ImageView;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->c:Landroid/widget/ImageView;

    .line 63
    .line 64
    const v0, 0x7f0a07ae

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->d:Landroid/widget/TextView;

    .line 74
    .line 75
    const v0, 0x7f0a07ac

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 83
    .line 84
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->e:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const v1, 0x7f0804d7

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->e:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSetting_item_arrows()Landroid/widget/ImageView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->c:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSetting_item_icon()Landroid/widget/ImageView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSetting_item_sleeptime()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSetting_item_text()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBackground(Z)V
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
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    .line 8
    .line 9
    const v1, 0x7f0603e2

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    .line 20
    .line 21
    const v1, 0x7f0603e5

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    .line 43
    .line 44
    const v1, 0x7f0603e3

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    .line 55
    .line 56
    const v1, 0x7f0603d7

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method public setSetting_item_arrows(Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->c:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-void
.end method

.method public setSetting_item_icon(Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-void
.end method

.method public setSetting_item_sleeptime(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSetting_item_text(Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SettingItem;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    return-void
.end method
