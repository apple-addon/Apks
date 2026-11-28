.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;

    .line 6
    .line 7
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isSubscriptionHiFi(Lc6/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
