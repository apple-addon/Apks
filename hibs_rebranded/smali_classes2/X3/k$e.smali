.class public final LX3/k$e;
.super LX3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final c:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX3/k;Ljava/lang/Class;LG3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LX3/k;-><init>(LX3/k;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LX3/k$e;->b:Ljava/lang/Class;

    .line 5
    .line 6
    iput-object p3, p0, LX3/k$e;->c:LG3/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public m(Ljava/lang/Class;LG3/o;)LX3/k;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LX3/k;"
        }
    .end annotation

    .line 1
    new-instance v6, LX3/k$a;

    .line 2
    .line 3
    iget-object v2, p0, LX3/k$e;->b:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v3, p0, LX3/k$e;->c:LG3/o;

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v1, p0

    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-direct/range {v0 .. v5}, LX3/k$a;-><init>(LX3/k;Ljava/lang/Class;LG3/o;Ljava/lang/Class;LG3/o;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public n(Ljava/lang/Class;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/k$e;->b:Ljava/lang/Class;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LX3/k$e;->c:LG3/o;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method
