.class public Lcom/auraudio/music/Activity/Main3Activity$d;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Main3Activity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Main3Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity$d;->a:Lcom/auraudio/music/Activity/Main3Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    const-string p1, "Main3Activity"

    .line 2
    .line 3
    const-string p2, "onReceive: \u9000\u51fa\u7eaf\u97f3\u6a21\u5f0f\u63d0\u793a"

    .line 4
    .line 5
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method
