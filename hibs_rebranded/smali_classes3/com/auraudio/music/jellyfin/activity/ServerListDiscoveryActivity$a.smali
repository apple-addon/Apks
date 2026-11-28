.class public Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;->B3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "LA5/e$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;->i:Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;->o(Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

.method private synthetic o(Ljava/lang/String;Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p2, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {p2}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    invoke-virtual {p2, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string v0, "serverUrl"

    .line 14
    .line 15
    invoke-virtual {p2, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;->i:Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;

    .line 19
    .line 20
    const/4 v0, -0x1

    .line 21
    invoke-virtual {p1, v0, p2}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;->i:Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, LA5/e$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;->n(LL6/c;LA5/e$b;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;LA5/e$b;I)V
    .locals 1

    .line 1
    invoke-virtual {p2}, LA5/e$b;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const p3, 0x7f0a04ba

    .line 6
    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 11
    .line 12
    .line 13
    const p3, 0x7f0a04bc

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p3, p2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 17
    .line 18
    .line 19
    const p3, 0x7f0a06cc

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    invoke-virtual {p1, p3, v0}, LL6/c;->B(II)LL6/c;

    .line 24
    .line 25
    .line 26
    const p3, 0x7f0a01e9

    .line 27
    .line 28
    .line 29
    const/16 v0, 0x8

    .line 30
    .line 31
    invoke-virtual {p1, p3, v0}, LL6/c;->B(II)LL6/c;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance p3, Lu5/U;

    .line 39
    .line 40
    invoke-direct {p3, p0, p2}, Lu5/U;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity$a;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
