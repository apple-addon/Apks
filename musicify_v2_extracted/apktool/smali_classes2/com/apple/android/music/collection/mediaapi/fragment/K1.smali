.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/K1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 13
    .line 14
    check-cast p1, Lq8/u3;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/views/EmojiKeyboard;->e1(Lq8/u3;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, Lq8/u3;->Y:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 26
    .line 27
    check-cast v0, Lq8/R1;

    .line 28
    .line 29
    iget-object p0, v0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    iget-object v0, v0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setPlaylistSearchTerm(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    if-nez p2, :cond_1

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
