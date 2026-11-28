.class public final Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "",
        "onUpdate",
        "",
        "payload",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_3

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/library2/J$a;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne p1, v2, :cond_3

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/apple/android/music/library2/J$a;->c:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p1, 0x0

    .line 60
    :goto_0
    sget v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 61
    .line 62
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 71
    .line 72
    invoke-virtual {p1, v2}, Lcom/apple/android/music/common/BaseActivityFragment;->setDownloadedMusicMode(Z)V

    .line 73
    .line 74
    .line 75
    invoke-static {v2}, Lja/Y;->u(Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setDownloadedMusicMode(Z)V

    .line 83
    .line 84
    .line 85
    invoke-static {v0}, Lja/Y;->u(Z)V

    .line 86
    .line 87
    .line 88
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;->this$0:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->t1()Lkc/a;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->initializeToolbarCollapseViewVisible(Lkc/a;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    return-void
.end method
