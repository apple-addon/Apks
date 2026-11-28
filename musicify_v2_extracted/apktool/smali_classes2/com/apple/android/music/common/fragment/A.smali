.class public final synthetic Lcom/apple/android/music/common/fragment/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

.field public final synthetic b:LNj/J0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;LNj/J0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/A;->a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/A;->b:LNj/J0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/A;->a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/A;->b:LNj/J0;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
