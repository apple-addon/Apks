.class public final Lcom/apple/android/music/common/views/a0;
.super LA5/b;
.source "MusicApp"


# instance fields
.field public final l:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/G;Landroidx/lifecycle/u;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V
    .locals 1

    .line 1
    const-string v0, "vm"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, LA5/b;-><init>(Landroidx/fragment/app/G;Landroidx/lifecycle/u;)V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, Lcom/apple/android/music/common/views/a0;->l:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/a0;->l:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiGroups()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, -0x1

    .line 15
    :goto_0
    add-int/lit8 p0, p0, 0x1

    .line 16
    .line 17
    return p0
.end method

.method public final y(I)Landroidx/fragment/app/o;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/Q;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/views/Q;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/views/a0;->l:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiGroups()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    add-int/lit8 p1, p1, -0x1

    .line 20
    .line 21
    invoke-static {p1, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->getId()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    :goto_0
    const-string p1, "groupId"

    .line 36
    .line 37
    invoke-virtual {v1, p1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method
