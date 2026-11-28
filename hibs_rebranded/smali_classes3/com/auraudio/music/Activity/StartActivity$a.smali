.class public Lcom/auraudio/music/Activity/StartActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/X1$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StartActivity;->J2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/auraudio/music/Activity/StartActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StartActivity;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StartActivity$a;->b:Lcom/auraudio/music/Activity/StartActivity;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/StartActivity$a;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/StartActivity$a;->a:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartActivity$a;->b:Lcom/auraudio/music/Activity/StartActivity;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/Activity/StartActivity;->F2(Lcom/auraudio/music/Activity/StartActivity;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->exitApp()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartActivity$a;->b:Lcom/auraudio/music/Activity/StartActivity;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/StartActivity$a;->b:Lcom/auraudio/music/Activity/StartActivity;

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
