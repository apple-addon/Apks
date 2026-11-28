.class public final synthetic Lcom/auraudio/music/Activity/w3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/w3;->a:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;

    iput p2, p0, Lcom/auraudio/music/Activity/w3;->b:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/w3;->a:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;

    iget v1, p0, Lcom/auraudio/music/Activity/w3;->b:I

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->m(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;ILandroid/view/View;)V

    return-void
.end method
