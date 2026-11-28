.class public final synthetic LX3/x;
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
    iput p2, p0, LX3/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX3/x;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LX3/x;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LX3/x;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 10
    .line 11
    iget-object p0, v1, Landroidx/appcompat/widget/Toolbar;->r0:Landroidx/appcompat/widget/Toolbar$f;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/Toolbar$f;->b:Landroidx/appcompat/view/menu/h;

    .line 17
    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/h;->collapseActionView()Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void

    .line 24
    :pswitch_0
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 25
    .line 26
    check-cast v1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 27
    .line 28
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_4

    .line 33
    .line 34
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isAdded()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_4

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    invoke-virtual {v1, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->showLoader(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, v1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    iget-object p0, v0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->V()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    if-lez p0, :cond_3

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    sget-object p0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 64
    .line 65
    invoke-interface {v1, p0}, Lcom/apple/android/music/library2/J;->a1(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    :goto_1
    return-void

    .line 69
    :pswitch_1
    check-cast v1, Landroidx/media3/exoplayer/drm/a;

    .line 70
    .line 71
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/drm/a;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_2
    check-cast v1, LX3/q$c;

    .line 76
    .line 77
    iget-object p0, v1, LX3/q$a;->a:Landroid/view/Choreographer;

    .line 78
    .line 79
    invoke-static {p0, v1}, LX3/w;->b(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
