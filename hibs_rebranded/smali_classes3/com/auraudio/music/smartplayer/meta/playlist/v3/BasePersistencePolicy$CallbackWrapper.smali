.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CallbackWrapper"
.end annotation


# instance fields
.field callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

.field name:Ljava/lang/String;

.field priority:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->priority:I

    .line 11
    .line 12
    return-void
.end method
