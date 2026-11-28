.class public Lcom/auraudio/music/ui/fragment/g1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/g1;->u1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/g1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/g1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$b;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$b;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->pauseGetItems()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$b;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/g1;->i:Lcom/auraudio/music/ui/fragment/N0;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/N0;->u1()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
