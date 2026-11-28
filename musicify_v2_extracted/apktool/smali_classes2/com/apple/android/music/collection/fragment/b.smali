.class public final synthetic Lcom/apple/android/music/collection/fragment/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/fragment/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/fragment/b;->b:Landroidx/fragment/app/o;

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
    iget-object v0, p0, Lcom/apple/android/music/collection/fragment/b;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/fragment/b;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 9
    .line 10
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSeeMoreCollectionItemView()Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, -0x1

    .line 19
    invoke-virtual {p0, v1, p1, v0}, Lh9/c;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->e1()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
