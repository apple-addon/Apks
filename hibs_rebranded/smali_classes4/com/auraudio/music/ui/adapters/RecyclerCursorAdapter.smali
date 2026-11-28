.class public abstract Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# instance fields
.field private mCursor:Landroid/database/Cursor;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getCursor()Landroid/database/Cursor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Landroid/database/Cursor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 17
    .line 18
    return-object p1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public abstract onBindViewHolder(Landroid/database/Cursor;Landroidx/recyclerview/widget/RecyclerView$E;I)V
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->getItem(I)Landroid/database/Cursor;

    move-result-object v0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->onBindViewHolder(Landroid/database/Cursor;Landroidx/recyclerview/widget/RecyclerView$E;I)V

    return-void
.end method

.method public swapCursor(Landroid/database/Cursor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/RecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
