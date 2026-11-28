.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    }
.end annotation


# static fields
.field public static final FLAG_COVER_EXIST_FILE:I = 0x2

.field public static final FLAG_CREATE_IF_NOT_EXIST:I = 0x1


# virtual methods
.method public abstract close()V
.end method

.method public abstract createReadChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract delete()Z
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract persistType()I
.end method

.method public abstract registerContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
.end method

.method public abstract rename(Ljava/lang/String;)Z
.end method

.method public abstract unregisterContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
.end method
