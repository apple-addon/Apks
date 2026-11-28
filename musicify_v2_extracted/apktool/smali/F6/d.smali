.class public final synthetic LF6/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LF6/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF6/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LF6/d;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LF6/d;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    invoke-virtual {v0, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->showLoader(Z)V

    .line 26
    .line 27
    .line 28
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    iget p0, p0, Lcom/airbnb/epoxy/s;->l:I

    .line 39
    .line 40
    if-nez p0, :cond_0

    .line 41
    .line 42
    sget-object p0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 43
    .line 44
    invoke-interface {v0, p0}, Lcom/apple/android/music/library2/J;->a1(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void

    .line 48
    :pswitch_0
    check-cast v0, Lcom/apple/android/medialibrary/results/i;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
