.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/local/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->a(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;Ljava/lang/Throwable;)V

    return-void
.end method
