.class public final Lxa/W;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/W$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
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

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;JLjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;JTT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/W;->a:Lja/l;

    .line 5
    .line 6
    iput-wide p2, p0, Lxa/W;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lxa/W;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/W;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/W$a;

    .line 4
    .line 5
    iget-wide v2, p0, Lxa/W;->b:J

    .line 6
    .line 7
    iget-object v4, p0, Lxa/W;->c:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3, v4}, Lxa/W$a;-><init>(Lja/N;JLjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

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
    iget-object v1, p0, Lxa/W;->a:Lja/l;

    .line 4
    .line 5
    iget-wide v2, p0, Lxa/W;->b:J

    .line 6
    .line 7
    iget-object v4, p0, Lxa/W;->c:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    move-object v0, v6

    .line 11
    invoke-direct/range {v0 .. v5}, Lxa/U;-><init>(Lja/l;JLjava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    invoke-static {v6}, LLa/a;->R(Lja/l;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
