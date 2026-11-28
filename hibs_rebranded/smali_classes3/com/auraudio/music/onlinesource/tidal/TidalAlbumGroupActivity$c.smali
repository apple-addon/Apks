.class public Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Lp6/a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Lp6/a;->d()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lp6/b;

    .line 16
    .line 17
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;Lp6/b;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
