.class public LR4/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR4/i;->x(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LR4/i;


# direct methods
.method public constructor <init>(LR4/i;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR4/i$a;->b:LR4/i;

    .line 2
    .line 3
    iput-boolean p2, p0, LR4/i$a;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LR4/i$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LR4/i$a;->b:LR4/i;

    .line 6
    .line 7
    invoke-static {v0}, LR4/i;->c(LR4/i;)Landroid/media/session/MediaSession;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LR4/i$a;->b:LR4/i;

    .line 15
    .line 16
    invoke-static {v0}, LR4/i;->c(LR4/i;)Landroid/media/session/MediaSession;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, LR4/i$a;->b:LR4/i;

    .line 26
    .line 27
    invoke-virtual {v0}, LR4/i;->v()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LR4/i$a;->b:LR4/i;

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {v0, v1}, LR4/i;->d(LR4/i;Landroid/content/Context;)Landroid/media/session/MediaSession;

    .line 37
    .line 38
    .line 39
    :goto_1
    return-void
.end method
