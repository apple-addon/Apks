.class public Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/ui/view/ThemeSelectView;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;->b:Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a079f

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity$a$a;->a:Lcom/auraudio/music/ui/view/ThemeSelectView;

    .line 16
    .line 17
    return-void
.end method
