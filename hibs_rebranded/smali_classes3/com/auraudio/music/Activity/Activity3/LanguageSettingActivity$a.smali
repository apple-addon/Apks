.class public Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;->w3(Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2, p1}, Lcom/auraudio/music/tools/LanguageTool;->setAppLanguage(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;)Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity$b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 30
    .line 31
    .line 32
    return-void
.end method
