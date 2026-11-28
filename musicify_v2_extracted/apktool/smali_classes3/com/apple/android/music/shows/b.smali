.class public final Lcom/apple/android/music/shows/b;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lcom/apple/android/music/shows/ShowsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/shows/ShowsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/b;->e:Lcom/apple/android/music/shows/ShowsFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 0

    .line 1
    sget-object p1, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/shows/b;->e:Lcom/apple/android/music/shows/ShowsFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->s1()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
