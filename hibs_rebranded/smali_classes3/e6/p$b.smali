.class public Le6/p$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/p;->m2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Le6/p;


# direct methods
.method public constructor <init>(Le6/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/p$b;->a:Le6/p;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Le6/p$b;->a:Le6/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->updateToken(Landroid/content/Context;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Le6/p$b;->a:Le6/p;

    .line 15
    .line 16
    invoke-static {p1}, Le6/p;->O1(Le6/p;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Le6/p$b;->a:Le6/p;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-static {p1, v0}, Le6/p;->P1(Le6/p;Z)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Le6/p$b;->a:Le6/p;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->clearLoginStatus(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Le6/p$b;->a:Le6/p;

    .line 15
    .line 16
    invoke-static {p1}, Le6/p;->O1(Le6/p;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Le6/p$b;->a:Le6/p;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-static {p1, v0}, Le6/p;->P1(Le6/p;Z)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le6/p$b;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
