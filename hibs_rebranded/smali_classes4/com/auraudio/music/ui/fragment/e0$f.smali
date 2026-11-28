.class public Lcom/auraudio/music/ui/fragment/e0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/e0;->s()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0$f;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callbackUpdateSelect(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0$f;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public callbackUpdateUI(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0$f;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0$f;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/e0;->A1(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0$f;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/e0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    const/16 v0, 0x8

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0$f;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/e0;->j()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    :goto_1
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/fragment/e0;->i(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
