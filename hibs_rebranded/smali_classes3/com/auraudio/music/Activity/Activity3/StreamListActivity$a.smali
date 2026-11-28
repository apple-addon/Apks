.class public Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/StreamListActivity;->B3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/Activity/Activity3/StreamListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/StreamListActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;->i:Lcom/auraudio/music/Activity/Activity3/StreamListActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;->o(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;->i:Lcom/auraudio/music/Activity/Activity3/StreamListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/StreamListActivity;->y3(Lcom/auraudio/music/Activity/Activity3/StreamListActivity;)Lcom/auraudio/music/Presenter/StreamListActivityPresenter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2, p1}, Lcom/auraudio/music/Presenter/StreamListActivityPresenter;->onItemOptionClick(Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;->n(LL6/c;Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;I)V
    .locals 2

    .line 1
    iget-object v0, p2, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->name:Ljava/lang/String;

    .line 2
    .line 3
    const v1, 0x7f0a04ba

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const v0, 0x7f0a04bc

    .line 10
    .line 11
    .line 12
    iget-object p2, p2, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->baseUrl:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, v0, p2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 15
    .line 16
    .line 17
    const p2, 0x7f0a06cc

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, LL6/c;->e(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p2, LB4/m4;

    .line 25
    .line 26
    invoke-direct {p2, p0, p3}, LB4/m4;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamListActivity$a;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
