.class public Lq7/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq7/b;->f(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Lq7/b;


# direct methods
.method public constructor <init>(Lq7/b;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq7/b$a;->c:Lq7/b;

    .line 2
    .line 3
    iput-boolean p2, p0, Lq7/b$a;->a:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lq7/b$a;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lq7/b$a;->a:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-boolean v0, p0, Lq7/b$a;->b:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lq7/b$a;->c:Lq7/b;

    .line 11
    .line 12
    invoke-static {v0}, Lq7/b;->a(Lq7/b;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->r(Z)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lq7/b$a;->c:Lq7/b;

    .line 21
    .line 22
    invoke-static {v0}, Lq7/b;->a(Lq7/b;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->p(Z)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Lq7/b$a;->c:Lq7/b;

    .line 31
    .line 32
    invoke-static {v0}, Lq7/b;->a(Lq7/b;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->n(Z)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method
