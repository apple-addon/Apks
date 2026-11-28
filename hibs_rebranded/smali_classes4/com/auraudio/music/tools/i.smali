.class public final synthetic Lcom/auraudio/music/tools/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final save(Lcom/hiby/music/sdk/MediaInfo;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/APPSettingTool;->a(Lcom/hiby/music/sdk/MediaInfo;)Z

    move-result p1

    return p1
.end method
