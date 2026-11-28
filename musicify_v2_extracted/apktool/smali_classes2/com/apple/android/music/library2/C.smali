.class public final Lcom/apple/android/music/library2/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/material/tabs/TabLayout$d;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/C;->a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/material/tabs/TabLayout$g;)V
    .locals 0

    .line 1
    iget p1, p1, Lcom/google/android/material/tabs/TabLayout$g;->d:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library2/C;->a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->U:I

    .line 6
    .line 7
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 8
    .line 9
    return-void
.end method

.method public final b(Lcom/google/android/material/tabs/TabLayout$g;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p1, Lcom/google/android/material/tabs/TabLayout$g;->d:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, -0x1

    .line 7
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library2/C;->a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 8
    .line 9
    iput p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->U:I

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 12
    .line 13
    return-void
.end method
