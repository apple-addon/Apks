.class public final synthetic Lcom/apple/android/music/collection/fragment/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/fragment/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/fragment/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/fragment/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/fragment/c;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->n(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 15
    .line 16
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSeeMoreCollectionItemView()Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, -0x1

    .line 25
    invoke-virtual {p0, v1, p1, v0}, Lh9/c;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 30
    .line 31
    check-cast v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object p1, v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    instance-of p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 44
    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    :goto_0
    if-eqz p0, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    new-instance p1, Lcom/apple/android/music/common/views/b0;

    .line 57
    .line 58
    const v0, 0x7f0a0772

    .line 59
    .line 60
    .line 61
    invoke-direct {p1, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
