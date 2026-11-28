.class public Lcom/auraudio/music/Activity/Activity3/WebdavActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/r2$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/WebdavActivity;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/WebdavActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/WebdavActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WebdavActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/WebdavActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/WebdavActivity$e;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WebdavActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/WebdavActivity;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/Activity/Activity3/WebdavActivity;->b:Lt5/p0;

    .line 4
    .line 5
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/WebdavActivity$e;->a:Ljava/lang/String;

    .line 6
    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move v5, p4

    .line 11
    move-object v7, p5

    .line 12
    invoke-interface/range {v1 .. v7}, Lt5/p0;->onLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WebdavActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/WebdavActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
