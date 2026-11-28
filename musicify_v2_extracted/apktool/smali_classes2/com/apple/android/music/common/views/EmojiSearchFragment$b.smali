.class public final Lcom/apple/android/music/common/views/EmojiSearchFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/SearchView$OnQueryTextListener;
.implements Landroidx/appcompat/widget/SearchView$m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/EmojiSearchFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/EmojiSearchFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/EmojiSearchFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment$b;->a:Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onQueryTextChange(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment$b;->a:Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->d:Landroidx/lifecycle/d0;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojisByText(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->b:Lcom/apple/android/music/common/views/X;

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/common/views/X;->e:Ljava/util/List;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 32
    .line 33
    .line 34
    :goto_1
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :cond_2
    const-string p0, "adapter"

    .line 37
    .line 38
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1
.end method

.method public final onQueryTextSubmit(Ljava/lang/String;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment$b;->a:Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->c:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0
.end method
