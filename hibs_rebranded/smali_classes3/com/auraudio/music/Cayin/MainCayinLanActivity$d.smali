.class public Lcom/auraudio/music/Cayin/MainCayinLanActivity$d;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/MainCayinLanActivity;->M3()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$d;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$d;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->E3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$d;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->D3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
