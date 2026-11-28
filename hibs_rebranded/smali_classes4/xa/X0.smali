.class public final Lxa/X0;
.super Lja/s;
.source "SourceFile"

# interfaces
.implements Lua/h;
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/X0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
        "TT;>;",
        "Lua/h<",
        "TT;>;",
        "Lua/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "TT;TT;TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/c<",
            "TT;TT;TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/X0;->a:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/X0;->b:Lra/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d()Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/W0;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/X0;->a:Lja/l;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/X0;->b:Lra/c;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lxa/W0;-><init>(Lja/l;Lra/c;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public p1(Lja/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/X0;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/X0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/X0;->b:Lra/c;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lxa/X0$a;-><init>(Lja/v;Lra/c;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public source()Lorg/reactivestreams/Publisher;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/X0;->a:Lja/l;

    .line 2
    .line 3
    return-object v0
.end method
