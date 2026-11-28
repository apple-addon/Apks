.class public final Lcom/apple/android/music/common/views/X;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/X$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Lcom/apple/android/music/common/views/X$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V
    .locals 1

    .line 1
    const-string v0, "emojiViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/common/views/X;->d:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/X;->e:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/common/views/X$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/X;->e:Ljava/util/List;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getEmojiInUnicode()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :cond_0
    const-string v0, "emp"

    .line 22
    .line 23
    :cond_1
    iget-object p1, p1, Lcom/apple/android/music/common/views/X$a;->u:Lq8/n3;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lq8/n3;->o0(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lq8/n3;->p0(Ljava/lang/Boolean;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/common/views/W;

    .line 34
    .line 35
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/views/W;-><init>(Lcom/apple/android/music/common/views/X;I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d020c

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p0, v0, p1, v1, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "inflate(...)"

    .line 20
    .line 21
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p0, Lq8/n3;

    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/common/views/X$a;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/X$a;-><init>(Lq8/n3;)V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method
