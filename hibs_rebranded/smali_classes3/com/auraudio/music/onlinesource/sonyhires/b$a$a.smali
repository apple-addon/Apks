.class public Lcom/auraudio/music/onlinesource/sonyhires/b$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/c$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b$a;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/b$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isLogin()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b$a;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/auraudio/music/onlinesource/sonyhires/b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b$a;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/auraudio/music/onlinesource/sonyhires/b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
