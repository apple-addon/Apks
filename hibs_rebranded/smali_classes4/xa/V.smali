.class public final Lxa/V;
.super Lja/s;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/V$a;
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

.field public final b:J


# direct methods
.method public constructor <init>(Lja/l;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/V;->a:Lja/l;

    .line 5
    .line 6
    iput-wide p2, p0, Lxa/V;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d()Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v6, Lxa/U;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/V;->a:Lja/l;

    .line 4
    .line 5
    iget-wide v2, p0, Lxa/V;->b:J

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v0, v6

    .line 10
    invoke-direct/range {v0 .. v5}, Lxa/U;-><init>(Lja/l;JLjava/lang/Object;Z)V

    .line 11
    .line 12
    .line 13
    invoke-static {v6}, LLa/a;->R(Lja/l;)Lja/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public p1(Lja/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/V;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/V$a;

    .line 4
    .line 5
    iget-wide v2, p0, Lxa/V;->b:J

    .line 6
    .line 7
    invoke-direct {v1, p1, v2, v3}, Lxa/V$a;-><init>(Lja/v;J)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
