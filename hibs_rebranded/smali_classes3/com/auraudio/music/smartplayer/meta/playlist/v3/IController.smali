.class interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract createCursor(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
.end method

.method public abstract destroyCursor(Landroid/database/Cursor;)V
.end method

.method public abstract readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
.end method

.method public abstract rename(Ljava/lang/String;)Z
.end method

.method public abstract writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
.end method
