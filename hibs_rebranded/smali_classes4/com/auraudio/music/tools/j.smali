.class public final synthetic Lcom/auraudio/music/tools/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onScanStart()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->g()V

    return-void
.end method
