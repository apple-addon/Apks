.class public final LUf/e0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LUf/Y$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUf/e0;->e()Ljava/util/Map;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LUf/Y$b<",
        "TK;",
        "Ljava/util/Collection<",
        "TV1;>;",
        "Ljava/util/Collection<",
        "TV2;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LUf/e0;


# direct methods
.method public constructor <init>(LUf/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUf/e0$a;->a:LUf/e0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 2
    .line 3
    iget-object p0, p0, LUf/e0$a;->a:LUf/e0;

    .line 4
    .line 5
    check-cast p0, LUf/d0;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    check-cast p2, Ljava/util/List;

    .line 11
    .line 12
    iget-object p0, p0, LUf/e0;->f:LUf/X;

    .line 13
    .line 14
    new-instance v0, LUf/T;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, LUf/T;-><init>(LUf/X;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, p2}, LUf/S;->a(LTf/e;Ljava/util/List;)Ljava/util/AbstractList;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
