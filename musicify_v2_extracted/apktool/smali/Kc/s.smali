.class public final LKc/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRf/q;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LKc/s;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LKc/s;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Llh/f;LRf/p;LI/k1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKc/s;->a:Ljava/lang/Object;

    iput-object p2, p0, LKc/s;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public o()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LKc/s;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Llh/f;

    .line 4
    .line 5
    iget-object v0, v0, Llh/f;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    iget-object p0, p0, LKc/s;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LRf/p;

    .line 12
    .line 13
    invoke-virtual {p0}, LRf/p;->o()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LRf/B;

    .line 18
    .line 19
    new-instance v1, LKf/f;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-direct {v1, v2}, LKf/f;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v2, LMf/p;

    .line 26
    .line 27
    invoke-direct {v2, v0, p0, v1}, LMf/p;-><init>(Landroid/content/Context;LRf/B;LKf/f;)V

    .line 28
    .line 29
    .line 30
    return-object v2
.end method
