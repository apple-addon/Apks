.class public final LW4/g;
.super Landroidx/recyclerview/widget/D;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final f:Landroidx/recyclerview/widget/RecyclerView;

.field public final g:Landroidx/recyclerview/widget/D$a;

.field public final h:LW4/g$a;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/D;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/D;->e:Landroidx/recyclerview/widget/D$a;

    .line 5
    .line 6
    iput-object v0, p0, LW4/g;->g:Landroidx/recyclerview/widget/D$a;

    .line 7
    .line 8
    new-instance v0, LW4/g$a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LW4/g$a;-><init>(LW4/g;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LW4/g;->h:LW4/g$a;

    .line 14
    .line 15
    iput-object p1, p0, LW4/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final j()Lx2/a;
    .locals 0

    .line 1
    iget-object p0, p0, LW4/g;->h:LW4/g$a;

    .line 2
    .line 3
    return-object p0
.end method
