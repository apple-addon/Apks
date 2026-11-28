.class public final synthetic Lz5/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;


# instance fields
.field public final synthetic a:Lz5/P;

.field public final synthetic b:Ly4/d;


# direct methods
.method public synthetic constructor <init>(Lz5/P;Ly4/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/E;->a:Lz5/P;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/E;->b:Ly4/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/E;->a:Lz5/P;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/E;->b:Ly4/d;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lz5/P;->C(Lz5/P;Ly4/d;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
