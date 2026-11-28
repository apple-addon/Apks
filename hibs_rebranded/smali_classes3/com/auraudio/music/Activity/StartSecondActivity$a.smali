.class public Lcom/auraudio/music/Activity/StartSecondActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/c$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StartSecondActivity;->y3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StartSecondActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StartSecondActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$a;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$a;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->u3(Lcom/auraudio/music/Activity/StartSecondActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$a;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->u3(Lcom/auraudio/music/Activity/StartSecondActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$a;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->u3(Lcom/auraudio/music/Activity/StartSecondActivity;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, " "

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v1, "android.intent.action.VIEW"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$a;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$a;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 49
    .line 50
    const v0, 0x7f130485

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    return-void
.end method
