.class public LM6/w0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/w0;->s()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/w0;


# direct methods
.method public constructor <init>(LM6/w0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/w0$a;->a:LM6/w0;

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
    iget-object v0, p0, LM6/w0$a;->a:LM6/w0;

    .line 2
    .line 3
    iget-object v0, v0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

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
    iget-object p1, p0, LM6/w0$a;->a:LM6/w0;

    .line 8
    .line 9
    invoke-virtual {p1}, LM6/w0;->updateUI()V

    .line 10
    .line 11
    .line 12
    :goto_0
    iget-object p1, p0, LM6/w0$a;->a:LM6/w0;

    .line 13
    .line 14
    invoke-virtual {p1}, LM6/w0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x8

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object v0, p0, LM6/w0$a;->a:LM6/w0;

    .line 28
    .line 29
    invoke-virtual {v0}, LM6/w0;->j()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :goto_1
    invoke-virtual {p1, v0}, LM6/w0;->i(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
