.class public Le6/p$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/p$d;->onComplete(Ljava/lang/String;)V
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
.field public final synthetic a:Le6/p$d;


# direct methods
.method public constructor <init>(Le6/p$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/p$d$a;->a:Le6/p$d;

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
    .locals 3

    .line 1
    iget-object v0, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 2
    .line 3
    iget-object v0, v0, Le6/p$d;->a:Le6/p;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 10
    .line 11
    iget-object v1, v1, Le6/p$d;->a:Le6/p;

    .line 12
    .line 13
    const v2, 0x7f13037e

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 24
    .line 25
    iget-object v0, v0, Le6/p$d;->a:Le6/p;

    .line 26
    .line 27
    iget-object v0, v0, Le6/p;->u:LP6/w1;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 38
    .line 39
    iget-object v0, v0, Le6/p$d;->a:Le6/p;

    .line 40
    .line 41
    iget-object v0, v0, Le6/p;->u:LP6/w1;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 47
    .line 48
    iget-object v0, v0, Le6/p$d;->a:Le6/p;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->saveQobuzToken(Landroid/content/Context;Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 62
    .line 63
    iget-object p1, p1, Le6/p$d;->a:Le6/p;

    .line 64
    .line 65
    invoke-static {p1}, Le6/p;->W1(Le6/p;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 69
    .line 70
    iget-object p1, p1, Le6/p$d;->a:Le6/p;

    .line 71
    .line 72
    invoke-static {p1}, Le6/p;->O1(Le6/p;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    invoke-static {}, Le6/p;->B1()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "handler\uff1aonError: "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 30
    .line 31
    iget-object p1, p1, Le6/p$d;->a:Le6/p;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v0, p0, Le6/p$d$a;->a:Le6/p$d;

    .line 38
    .line 39
    iget-object v0, v0, Le6/p$d;->a:Le6/p;

    .line 40
    .line 41
    const v1, 0x7f130379

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le6/p$d$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
