.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->C3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->y3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 15
    .line 16
    const-string v1, "audio_focus_other"

    .line 17
    .line 18
    invoke-virtual {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method
