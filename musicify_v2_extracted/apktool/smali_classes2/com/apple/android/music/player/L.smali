.class public final Lcom/apple/android/music/player/L;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/L$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Lcom/apple/android/music/player/L$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Landroid/view/LayoutInflater;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/CharSequence;

.field public g:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/player/L;->d:Landroid/view/LayoutInflater;

    .line 9
    .line 10
    const-string p1, ""

    .line 11
    .line 12
    iput-object p1, p0, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x2

    .line 14
    return p0

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 16
    .line 17
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final f(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 10
    .line 11
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/player/L$a;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/L;->f(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    iget-object p1, p1, Lcom/apple/android/music/player/L$a;->u:Landroidx/databinding/ViewDataBinding;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lq8/q9;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Lq8/q9;->o0(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    check-cast p1, Lq8/s9;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lq8/s9;->o0(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/L;->d:Landroid/view/LayoutInflater;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v1, 0x7f0d0416

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lq8/q9;

    .line 16
    .line 17
    new-instance p1, Lcom/apple/android/music/player/L$a;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/L$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 24
    .line 25
    const v1, 0x7f0d0417

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lq8/s9;

    .line 33
    .line 34
    iget-object p2, p0, Lq8/s9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v0, 0x7f0603d0

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 48
    .line 49
    .line 50
    new-instance p1, Lcom/apple/android/music/player/L$a;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/L$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 53
    .line 54
    .line 55
    return-object p1
.end method
