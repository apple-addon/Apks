.class public final Lcom/apple/android/music/common/z0;
.super LA5/b;
.source "MusicApp"


# instance fields
.field public final l:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/ReactionsFragment;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V
    .locals 1

    .line 1
    const-string v0, "vm"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LA5/b;-><init>(Landroidx/fragment/app/o;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/apple/android/music/common/z0;->l:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/z0;->l:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    add-int/lit8 p0, p0, 0x1

    .line 12
    .line 13
    return p0
.end method

.method public final y(I)Landroidx/fragment/app/o;
    .locals 2

    .line 1
    new-instance p0, Lcom/apple/android/music/common/I;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/common/I;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "position"

    .line 12
    .line 13
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
