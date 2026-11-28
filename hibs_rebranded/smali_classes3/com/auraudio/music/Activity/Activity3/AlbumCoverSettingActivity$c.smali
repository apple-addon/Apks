.class public Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->w3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ne p3, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;

    .line 11
    .line 12
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;I)I

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;

    .line 16
    .line 17
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/AlbumCoverSettingActivity;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
