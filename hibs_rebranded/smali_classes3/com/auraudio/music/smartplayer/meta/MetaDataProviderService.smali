.class public Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;,
        Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "MetaDataProviderService"

.field private static cueFileTypeToExtension:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final sProvider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->sProvider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 14
    .line 15
    const-string v1, "WAVE"

    .line 16
    .line 17
    const-string v2, "wav"

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 23
    .line 24
    const-string v1, "MP3"

    .line 25
    .line 26
    const-string v2, "mp3"

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 32
    .line 33
    const-string v1, "BINARY"

    .line 34
    .line 35
    const-string v2, "bin"

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->sProvider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 2
    .line 3
    return-object v0
.end method
