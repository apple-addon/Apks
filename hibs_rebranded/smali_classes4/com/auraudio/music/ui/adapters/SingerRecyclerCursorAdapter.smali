.class public Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;",
        ">;"
    }
.end annotation


# instance fields
.field private mContext:Landroid/content/Context;

.field private mCursor:Landroid/database/Cursor;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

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

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;I)V

    return-void
.end method

.method public onBindViewHolder(Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    invoke-interface {v0, p2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    const-string v0, "Name"

    invoke-interface {p2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    invoke-interface {p2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 4
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;
    .locals 2

    .line 2
    new-instance p1, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->mContext:Landroid/content/Context;

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0d01e7

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p2

    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter$MyViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;Landroid/view/View;)V

    return-object p1
.end method

.method public swapCursor(Landroid/database/Cursor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SingerRecyclerCursorAdapter;->mCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
