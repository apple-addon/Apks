.class public LM6/L1$c;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L1;->F1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/L1;


# direct methods
.method public constructor <init>(LM6/L1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L1$c;->a:LM6/L1;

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
    iget-object v0, p0, LM6/L1$c;->a:LM6/L1;

    .line 2
    .line 3
    iput-object p1, v0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {v0}, LM6/L1;->E1(LM6/L1;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
