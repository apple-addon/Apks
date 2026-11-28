.class public Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->v3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)[I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v0, v0

    .line 8
    return v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;->a:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->v3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)[I

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    aget v1, v1, p2

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setThemeIcon(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;->a:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;->a:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;->a:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->w3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-ne v0, p2, :cond_0

    .line 39
    .line 40
    const/4 p2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p2, 0x0

    .line 43
    :goto_0
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/view/ThemeSelectView;->setSelect(Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->x3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;I)I

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "custom"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->y3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;->z3(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d01d0

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance p2, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;

    .line 16
    .line 17
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;-><init>(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    return-object p2
.end method
