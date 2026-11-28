.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$a;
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDefaultLandScreen()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eq p2, p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 14
    .line 15
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->x3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
