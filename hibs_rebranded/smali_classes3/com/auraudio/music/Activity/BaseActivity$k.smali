.class public Lcom/auraudio/music/Activity/BaseActivity$k;
.super Landroidx/activity/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$k;->d:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/activity/y;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d()V
    .locals 2

    .line 1
    const-string v0, "###onBackPressedCallback"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/activity/y;->j(Z)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$k;->d:Lcom/auraudio/music/Activity/BaseActivity;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroidx/activity/ComponentActivity;->onBackPressed()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/activity/y;->j(Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    invoke-virtual {p0, v0}, Landroidx/activity/y;->j(Z)V

    .line 22
    .line 23
    .line 24
    throw v1
.end method
