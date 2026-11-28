.class public Lcom/auraudio/music/Activity/FileDirectoryActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/FileDirectoryActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/FileDirectoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/FileDirectoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$a;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$a;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->u3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->getpath_array()[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "PATH"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$a;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 18
    .line 19
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArraySharedPreference(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$a;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
