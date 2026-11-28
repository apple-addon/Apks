.class public LB7/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LB7/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Ljava/nio/charset/Charset;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/nio/charset/Charset;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LB7/i;->a:Ljava/nio/charset/Charset;

    return-void
.end method

.method public static synthetic d(LB7/i;Ljava/lang/String;Lr7/G;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LB7/i;->e(Ljava/lang/String;Lr7/G;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    check-cast p2, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LB7/i;->f(Lr7/L;Ljava/lang/String;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lr7/I;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/I;",
            ")",
            "Lu7/B<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lr7/I;->v()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LB7/b;

    .line 6
    .line 7
    invoke-direct {v1}, LB7/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, LB7/b;->c(Lr7/I;)Lu7/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v1, LB7/h;

    .line 15
    .line 16
    invoke-direct {v1, p0, v0}, LB7/h;-><init>(LB7/i;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v1}, Lu7/B;->G1(Lu7/a0;)Lu7/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final synthetic e(Ljava/lang/String;Lr7/G;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB7/i;->a:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-virtual {p2, v0}, Lr7/G;->L(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public f(Lr7/L;Ljava/lang/String;Ls7/a;)V
    .locals 2

    .line 1
    new-instance v0, LB7/b;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/b;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lr7/G;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/String;->getBytes()[B

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-direct {v1, p2}, Lr7/G;-><init>([B)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1, v1, p3}, LB7/b;->d(Lr7/L;Lr7/G;Ls7/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public getType()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
