.class public final LDi/a;
.super Lnj/g;
.source "MusicApp"


# static fields
.field public static final e:Ldj/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "clone"

    .line 2
    .line 3
    invoke-static {v0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LDi/a;->e:Ldj/f;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final h()Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/v;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 2
    .line 3
    sget-object v1, LEi/b0;->a:LEi/b0$a;

    .line 4
    .line 5
    sget-object v2, LDi/a;->e:Ldj/f;

    .line 6
    .line 7
    iget-object p0, p0, Lnj/g;->b:LHi/d;

    .line 8
    .line 9
    invoke-static {p0, v2, v0, v1}, LHi/X;->X0(LEi/e;Ldj/f;LEi/b$a;LEi/b0;)LHi/X;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {p0}, LHi/d;->H0()LEi/X;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 18
    .line 19
    invoke-static {p0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, LBi/m;->e()Luj/H;

    .line 24
    .line 25
    .line 26
    move-result-object v9

    .line 27
    sget-object v10, LEi/B;->OPEN:LEi/B;

    .line 28
    .line 29
    sget-object v11, LEi/q;->c:LEi/q$f;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    move-object v7, v6

    .line 33
    move-object v8, v6

    .line 34
    invoke-virtual/range {v3 .. v11}, LHi/X;->Z0(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;)LHi/X;

    .line 35
    .line 36
    .line 37
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
