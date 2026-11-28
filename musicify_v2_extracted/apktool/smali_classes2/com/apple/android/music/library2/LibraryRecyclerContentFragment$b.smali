.class public final Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/o;)V
    .locals 2

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, p0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    new-instance p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b$a;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b$a;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/o;->a(Ld5/b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
