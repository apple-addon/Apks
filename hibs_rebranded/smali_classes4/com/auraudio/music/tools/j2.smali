.class public final synthetic Lcom/auraudio/music/tools/j2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/SettingItemTool;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/user/Callback;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/j2;->a:Lcom/auraudio/music/tools/SettingItemTool;

    iput-object p2, p0, Lcom/auraudio/music/tools/j2;->b:Lcom/auraudio/music/smartplayer/user/Callback;

    iput-boolean p3, p0, Lcom/auraudio/music/tools/j2;->c:Z

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/j2;->a:Lcom/auraudio/music/tools/SettingItemTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/j2;->b:Lcom/auraudio/music/smartplayer/user/Callback;

    iget-boolean v2, p0, Lcom/auraudio/music/tools/j2;->c:Z

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/SettingItemTool;->a(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V

    return-void
.end method
