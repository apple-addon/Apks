.class public LWi/d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LWi/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final a:LWi/x;

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LWi/d;


# direct methods
.method public constructor <init>(LWi/d;LWi/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWi/x;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/d$b;->c:LWi/d;

    .line 5
    .line 6
    iput-object p2, p0, LWi/d$b;->a:LWi/x;

    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LWi/d$b;->b:Ljava/util/ArrayList;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LWi/d$b;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LWi/d$b;->c:LWi/d;

    .line 10
    .line 11
    iget-object v1, v1, LWi/d;->b:Ljava/util/HashMap;

    .line 12
    .line 13
    iget-object p0, p0, LWi/d$b;->a:LWi/x;

    .line 14
    .line 15
    invoke-interface {v1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final b(Ldj/b;LJi/b;)LWi/u$a;
    .locals 1

    .line 1
    iget-object v0, p0, LWi/d$b;->c:LWi/d;

    .line 2
    .line 3
    iget-object v0, v0, LWi/d;->a:LWi/e;

    .line 4
    .line 5
    iget-object p0, p0, LWi/d$b;->b:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p0}, LWi/f;->q(Ldj/b;LJi/b;Ljava/util/List;)LWi/k;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
