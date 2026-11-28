.class public LB7/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LB7/a<",
        "Lr7/G;",
        ">;"
    }
.end annotation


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
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public bridge synthetic b(Lr7/L;Ljava/lang/Object;Ls7/a;)V
    .locals 0

    .line 1
    check-cast p2, Lr7/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LB7/b;->d(Lr7/L;Lr7/G;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lr7/I;)Lu7/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/I;",
            ")",
            "Lu7/B<",
            "Lr7/G;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lr7/G;

    .line 2
    .line 3
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LB7/b$a;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1}, LB7/b$a;-><init>(LB7/b;Lr7/I;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, LB7/b$b;

    .line 12
    .line 13
    invoke-direct {v2, p0, v0}, LB7/b$b;-><init>(LB7/b;Lr7/G;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v2}, Lr7/I;->m(Ls7/d;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, LB7/b$c;

    .line 20
    .line 21
    invoke-direct {v2, p0, v1, v0}, LB7/b$c;-><init>(LB7/b;Lu7/Y;Lr7/G;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v2}, Lr7/I;->L(Ls7/a;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method

.method public d(Lr7/L;Lr7/G;Ls7/a;)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, Lr7/b0;->m(Lr7/L;Lr7/G;Ls7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getType()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Lr7/G;

    .line 2
    .line 3
    return-object v0
.end method
