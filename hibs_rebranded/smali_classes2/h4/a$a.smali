.class public Lh4/a$a;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh4/a;->onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public e:Li4/h;

.field public final synthetic f:Landroidx/recyclerview/widget/GridLayoutManager;

.field public final synthetic g:Lh4/a;


# direct methods
.method public constructor <init>(Lh4/a;Landroidx/recyclerview/widget/GridLayoutManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh4/a$a;->g:Lh4/a;

    .line 2
    .line 3
    iput-object p2, p0, Lh4/a$a;->f:Landroidx/recyclerview/widget/GridLayoutManager;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lh4/a$a;->g:Lh4/a;

    .line 2
    .line 3
    invoke-static {v0}, Lh4/a;->c(Lh4/a;)Lj4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lh4/a$a;->g:Lh4/a;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Lh4/a;->getItemViewType(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lj4/a;->f(I)Li4/h;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lh4/a$a;->e:Li4/h;

    .line 18
    .line 19
    iget-object v0, p0, Lh4/a$a;->f:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p1, v0}, Li4/h;->h(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method
