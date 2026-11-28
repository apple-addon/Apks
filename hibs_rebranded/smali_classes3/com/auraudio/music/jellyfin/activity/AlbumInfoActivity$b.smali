.class public Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$b;
.super LB4/L;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/TextView;

.field public final synthetic b:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$b;->b:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$b;->a:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-direct {p0}, LB4/L;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$b;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p1, LB4/L$a;->c:LB4/L$a;

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-ne p2, p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$b;->a:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object p1, LB4/L$a;->a:LB4/L$a;

    .line 24
    .line 25
    if-ne p2, p1, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$b;->a:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    :goto_0
    return-void
.end method
