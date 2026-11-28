.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->U3(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lp6/d;->d()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroid/widget/ImageView;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 35
    .line 36
    iget-object v3, v3, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->p:LS7/c;

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2, v3}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
