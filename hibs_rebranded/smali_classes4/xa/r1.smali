.class public final Lxa/r1;
.super Lja/s;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/r1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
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


# direct methods
.method public constructor <init>(Lja/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/r1;->a:Lja/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d()Lja/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/q1;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/r1;->a:Lja/l;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lxa/q1;-><init>(Lja/l;Ljava/lang/Object;Z)V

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
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/r1;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/r1$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lxa/r1$a;-><init>(Lja/v;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
