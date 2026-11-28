.class public final LXc/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXc/g$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/HashMap;

.field public final b:LXc/i$b;


# direct methods
.method public constructor <init>(LXc/i$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LXc/g;->a:Ljava/util/HashMap;

    .line 10
    .line 11
    iput-object p1, p0, LXc/g;->b:LXc/i$b;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/bumptech/glide/c;Landroidx/lifecycle/u;Landroidx/fragment/app/G;Z)Lcom/bumptech/glide/l;
    .locals 3

    .line 1
    invoke-static {}, Led/l;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Led/l;->a()V

    .line 5
    .line 6
    .line 7
    iget-object p4, p0, LXc/g;->a:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {p4, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/bumptech/glide/l;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    new-instance v0, LXc/e;

    .line 18
    .line 19
    invoke-direct {v0, p3}, LXc/e;-><init>(Landroidx/lifecycle/u;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, LXc/g$b;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, LXc/g;->b:LXc/i$b;

    .line 28
    .line 29
    invoke-interface {v2, p2, v0, v1, p1}, LXc/i$b;->a(Lcom/bumptech/glide/c;LXc/d;LXc/j;Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p4, p3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    new-instance p2, LXc/g$a;

    .line 37
    .line 38
    invoke-direct {p2, p0, p3}, LXc/g$a;-><init>(LXc/g;Landroidx/lifecycle/u;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p2}, LXc/e;->c(LXc/f;)V

    .line 42
    .line 43
    .line 44
    if-eqz p5, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/bumptech/glide/l;->k()V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-object p1

    .line 50
    :cond_1
    return-object v0
.end method
