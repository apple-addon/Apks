.class public final Lxa/g;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lua/b<",
        "Ljava/lang/Boolean;",
        ">;"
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

.field public final b:Lra/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/r<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lra/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/r<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/g;->a:Lja/l;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/g;->b:Lra/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/g;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/g$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/g;->b:Lra/r;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lxa/g$a;-><init>(Lja/N;Lra/r;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public d()Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/f;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/g;->a:Lja/l;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/g;->b:Lra/r;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lxa/f;-><init>(Lja/l;Lra/r;)V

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
