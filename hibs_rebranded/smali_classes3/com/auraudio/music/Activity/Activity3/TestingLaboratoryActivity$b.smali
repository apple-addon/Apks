.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$b;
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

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
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/SmartAv;->setAndroidFloatPCMEnable(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, "android_float_output"

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 15
    .line 16
    invoke-virtual {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
