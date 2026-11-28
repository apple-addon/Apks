.class public final synthetic Lcom/apple/android/music/player/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/player/A;

.field public final synthetic c:Lkotlin/jvm/internal/F;

.field public final synthetic d:Ljava/lang/StringBuilder;

.field public final synthetic e:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(ZLcom/apple/android/music/player/A;Lkotlin/jvm/internal/F;Ljava/lang/StringBuilder;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player/m;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/m;->b:Lcom/apple/android/music/player/A;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/m;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/m;->d:Ljava/lang/StringBuilder;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/m;->e:Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/player/m;->a:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/player/m;->b:Lcom/apple/android/music/player/A;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player/m;->c:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iget-object v2, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Landroid/view/ViewGroup;

    .line 16
    .line 17
    sget-object v3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const v4, 0x7f0d041a

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x1

    .line 23
    invoke-static {v1, v4, v2, v5, v3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lq8/y9;

    .line 28
    .line 29
    iget-object v1, v1, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    const-string v2, "lyricsPronunciationVerticalContainer"

    .line 32
    .line 33
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 39
    .line 40
    const v3, 0x7f0d0412

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v3, v1, v5, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lq8/i9;

    .line 48
    .line 49
    iget-object v2, v0, Lq8/i9;->X:Landroid/widget/LinearLayout;

    .line 50
    .line 51
    iget-object v3, p0, Lcom/apple/android/music/player/m;->d:Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v3}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutDirection(I)V

    .line 62
    .line 63
    .line 64
    if-eqz p1, :cond_0

    .line 65
    .line 66
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 67
    .line 68
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/m;->e:Lkotlin/jvm/internal/F;

    .line 72
    .line 73
    iget-object p1, v0, Lq8/i9;->X:Landroid/widget/LinearLayout;

    .line 74
    .line 75
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 76
    .line 77
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
