.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/local/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/FileFilter;


# instance fields
.field public final synthetic a:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/c;->a:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/io/File;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/c;->a:Ljava/util/List;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->a(Ljava/util/List;Ljava/io/File;)Z

    move-result p1

    return p1
.end method
