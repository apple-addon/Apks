.class public Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->FONT_SIZE_SETTINGS:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;

    .line 8
    .line 9
    invoke-virtual {p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;->w3(Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;)Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity$a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 22
    .line 23
    .line 24
    return-void
.end method
