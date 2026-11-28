.class public Lcom/auraudio/music/ui/widgets/indexable/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/indexable/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:I

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/indexable/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/indexable/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->c:Lcom/auraudio/music/ui/widgets/indexable/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/widgets/indexable/a;Lcom/auraudio/music/ui/widgets/indexable/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a$d;-><init>(Lcom/auraudio/music/ui/widgets/indexable/a;)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/indexable/a$d;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->a:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/indexable/a$d;Landroidx/recyclerview/widget/RecyclerView;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->c:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    move-object v3, v0

    .line 19
    check-cast v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 20
    .line 21
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/ui/widgets/indexable/a;->a(Lcom/auraudio/music/ui/widgets/indexable/a;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/LinearLayoutManager;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 26
    .line 27
    iget v2, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->a:I

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :catch_0
    move-exception v0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 36
    .line 37
    iget v1, p0, Lcom/auraudio/music/ui/widgets/indexable/a$d;->a:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :goto_1
    return-void
.end method
