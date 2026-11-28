.class public Lcom/auraudio/music/Activity/MainMusicActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;->d4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$d;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$d;->a:Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/MainMusicActivity$d;->b:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$d;->a:Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$d;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "IS_UPLOAD_INFORMATION"

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$d;->b:LP6/A;

    .line 16
    .line 17
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
