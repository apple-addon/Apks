.class public Lm6/C$i$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/C$i$a;->a(Lc6/b;)V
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
.field public final synthetic a:Lm6/C$i$a;


# direct methods
.method public constructor <init>(Lm6/C$i$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/C$i$a$a;->a:Lm6/C$i$a;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lm6/C$i$a$a;->a:Lm6/C$i$a;

    .line 2
    .line 3
    iget-object p1, p1, Lm6/C$i$a;->b:Lm6/C$i;

    .line 4
    .line 5
    iget-object p1, p1, Lm6/C$i;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f130053

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lm6/C;->u()V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Ln6/c;

    .line 29
    .line 30
    const-string v1, "playlists"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ln6/c;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lm6/C$i$a$a;->a:Lm6/C$i$a;

    .line 2
    .line 3
    iget-object p1, p1, Lm6/C$i$a;->b:Lm6/C$i;

    .line 4
    .line 5
    iget-object p1, p1, Lm6/C$i;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f1302af

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lm6/C;->u()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/C$i$a$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
