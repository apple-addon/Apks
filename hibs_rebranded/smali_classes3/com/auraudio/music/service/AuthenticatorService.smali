.class public Lcom/auraudio/music/service/AuthenticatorService;
.super Landroid/app/Service;
.source "SourceFile"


# instance fields
.field public a:Lcom/auraudio/music/widget/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/service/AuthenticatorService;->a:Lcom/auraudio/music/widget/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/accounts/AbstractAccountAuthenticator;->getIBinder()Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public onCreate()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/a;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/service/AuthenticatorService;->a:Lcom/auraudio/music/widget/a;

    .line 7
    .line 8
    return-void
.end method
