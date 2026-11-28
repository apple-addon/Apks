.class synthetic Lcom/auraudio/music/tools/AudioOptionTool$33;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/AudioOptionTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$hiby$music$smartlink$source$ActionMsg:[I

.field static final synthetic $SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/source/ActionMsg;->values()[Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool$33;->$SwitchMap$com$hiby$music$smartlink$source$ActionMsg:[I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    :try_start_0
    sget-object v2, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    :catch_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/PlayMode;->values()[Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    array-length v0, v0

    .line 24
    new-array v0, v0, [I

    .line 25
    .line 26
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool$33;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 27
    .line 28
    :try_start_1
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    aput v1, v0, v2
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 35
    .line 36
    :catch_1
    return-void
.end method
