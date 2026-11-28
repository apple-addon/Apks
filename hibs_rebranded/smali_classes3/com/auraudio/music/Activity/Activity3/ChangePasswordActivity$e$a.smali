.class public Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->a(Lcom/auraudio/music/smartplayer/user/Response;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 4
    .line 5
    const v1, 0x7f1304b1

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
