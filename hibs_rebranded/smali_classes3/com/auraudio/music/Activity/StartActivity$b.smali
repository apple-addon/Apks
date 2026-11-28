.class public Lcom/auraudio/music/Activity/StartActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/W1$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StartActivity;->K2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StartActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StartActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StartActivity$b;->a:Lcom/auraudio/music/Activity/StartActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartActivity$b;->a:Lcom/auraudio/music/Activity/StartActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/StartActivity;->F2(Lcom/auraudio/music/Activity/StartActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->exitApp()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public b(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartActivity$b;->a:Lcom/auraudio/music/Activity/StartActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/StartActivity;->E2(Lcom/auraudio/music/Activity/StartActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/auraudio/music/tools/Util;->HAS_READ_USER_AND_PRIMAEY_POLICY:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Activity/StartActivity$b;->a:Lcom/auraudio/music/Activity/StartActivity;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {p1, v0, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
