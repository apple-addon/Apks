.class public Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/DownloadPictureTools$DownLoadPictureLisenner;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d$a;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailued()V
    .locals 0

    return-void
.end method

.method public onSuccess(Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d$a;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;->b:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->b(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;Landroid/graphics/Bitmap;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "tag-d 1.19 MusicOlinGetCoverAndLrcMessageUplod get music file: "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d$a;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;->b:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->c(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)LI4/b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0, p1}, LI4/b;->n(Ljava/io/File;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d$a;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$d;->b:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->a()V

    .line 51
    .line 52
    .line 53
    return-void
.end method
