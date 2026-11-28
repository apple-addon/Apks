.class public final Lcom/apple/android/music/common/views/EmojiKeyboard$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/EmojiKeyboard;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/viewmodel/EmojiBar;

.field public final synthetic b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

.field public final synthetic c:Lcom/apple/android/music/common/views/Y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/viewmodel/EmojiBar;Lcom/apple/android/music/player/viewmodel/EmojiBar;Lcom/apple/android/music/common/views/EmojiKeyboard;Lcom/apple/android/music/common/views/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;->a:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;->c:Lcom/apple/android/music/common/views/Y;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;->c:Lcom/apple/android/music/common/views/Y;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/common/views/Y;->b:Landroid/view/View;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;->a:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    div-int/lit8 v4, v2, 0x2

    .line 16
    .line 17
    int-to-float v5, v4

    .line 18
    cmpg-float v3, v3, v5

    .line 19
    .line 20
    if-gez v3, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    iget v6, v6, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 33
    .line 34
    sub-int/2addr v6, v4

    .line 35
    int-to-float v4, v6

    .line 36
    cmpl-float v3, v3, v4

    .line 37
    .line 38
    if-lez v3, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 45
    .line 46
    int-to-float v1, v1

    .line 47
    int-to-float v2, v2

    .line 48
    sub-float/2addr v1, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    sub-float/2addr v1, v5

    .line 55
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroid/view/View;->setX(F)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v0, Lcom/apple/android/music/common/views/Y;->b:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    int-to-float v1, v1

    .line 67
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    div-int/lit8 v0, v0, 0x2

    .line 72
    .line 73
    int-to-float v0, v0

    .line 74
    add-float/2addr v1, v0

    .line 75
    invoke-virtual {p0, v1}, Landroid/view/View;->setY(F)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
