.class public Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d$a;->b:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d$a;->b:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;->b:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;->b(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget v1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$d$a;->a:I

    .line 10
    .line 11
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lp6/b;

    .line 16
    .line 17
    invoke-static {v0, p1}, Le6/x;->Y(Landroid/content/Context;Lp6/b;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
