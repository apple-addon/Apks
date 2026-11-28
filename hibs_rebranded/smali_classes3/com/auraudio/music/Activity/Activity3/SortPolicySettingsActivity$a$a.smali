.class public Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSortCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->z3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSortStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->z3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSorting(II)V
    .locals 0

    return-void
.end method
