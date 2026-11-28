.class public LQ2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/i;


# instance fields
.field public a:LQ2/i$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public b()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public d(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method

.method public f(LM2/c;)LO2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            ")",
            "LO2/l<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public g(LQ2/i$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ2/j;->a:LQ2/i$a;

    .line 2
    .line 3
    return-void
.end method

.method public h(LM2/c;LO2/l;)LO2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            "LO2/l<",
            "*>;)",
            "LO2/l<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LQ2/j;->a:LQ2/i$a;

    .line 2
    .line 3
    invoke-interface {p1, p2}, LQ2/i$a;->d(LO2/l;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method
