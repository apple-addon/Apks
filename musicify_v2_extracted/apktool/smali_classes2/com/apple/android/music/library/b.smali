.class public final synthetic Lcom/apple/android/music/library/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/b;->a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/b;->a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->p(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
