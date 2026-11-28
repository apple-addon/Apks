.class public LM6/G1$a;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/G1;->G1(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:LM6/G1;


# direct methods
.method public constructor <init>(LM6/G1;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/G1$a;->f:LM6/G1;

    .line 2
    .line 3
    iput-boolean p2, p0, LM6/G1$a;->e:Z

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public f(I)I
    .locals 3

    .line 1
    iget-object v0, p0, LM6/G1$a;->f:LM6/G1;

    .line 2
    .line 3
    iget-object v0, v0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x4

    .line 10
    const/4 v1, 0x3

    .line 11
    const/4 v2, 0x5

    .line 12
    if-eq p1, v0, :cond_1

    .line 13
    .line 14
    if-eq p1, v2, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-boolean p1, p0, LM6/G1$a;->e:Z

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    :goto_0
    const/4 v1, 0x5

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-boolean p1, p0, LM6/G1$a;->e:Z

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    :goto_1
    return v1
.end method
