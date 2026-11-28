.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 10
    .line 11
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;->a:I

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$i$a;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
