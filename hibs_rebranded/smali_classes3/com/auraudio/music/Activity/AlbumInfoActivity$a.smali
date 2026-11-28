.class public Lcom/auraudio/music/Activity/AlbumInfoActivity$a;
.super LB4/L;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumInfoActivity;->E3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, LB4/L;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStateChanged(Lcom/google/android/material/appbar/AppBarLayout;LB4/L$a;)V
    .locals 1

    .line 1
    sget-object p1, LB4/L$a;->b:LB4/L$a;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->z3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/TextView;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p1, LB4/L$a;->c:LB4/L$a;

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p2, p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->z3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/TextView;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object p1, LB4/L$a;->a:LB4/L$a;

    .line 32
    .line 33
    if-ne p2, p1, :cond_2

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->z3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/TextView;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void
.end method
