.class public LLb/e;
.super LLb/l;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ldb/F;Ldb/g;Ldb/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/F;",
            "Ldb/g<",
            "LLb/k;",
            ">;",
            "Ldb/v;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LLb/l;-><init>(Ldb/F;Ldb/g;Ldb/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c(LLb/k;)Ldb/F;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    new-instance v14, LLb/P;

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/l;->f()Ldb/F;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface/range {p1 .. p1}, LLb/k;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface/range {p1 .. p1}, LLb/k;->getAttributes()I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    invoke-interface/range {p1 .. p1}, LLb/k;->d()J

    .line 16
    .line 17
    .line 18
    move-result-wide v6

    .line 19
    invoke-interface/range {p1 .. p1}, LLb/k;->l()J

    .line 20
    .line 21
    .line 22
    move-result-wide v8

    .line 23
    invoke-interface/range {p1 .. p1}, LLb/k;->w()J

    .line 24
    .line 25
    .line 26
    move-result-wide v10

    .line 27
    invoke-interface/range {p1 .. p1}, LLb/k;->length()J

    .line 28
    .line 29
    .line 30
    move-result-wide v12

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x1

    .line 33
    move-object v0, v14

    .line 34
    invoke-direct/range {v0 .. v13}, LLb/P;-><init>(Ldb/F;Ljava/lang/String;ZIIJJJJ)V

    .line 35
    .line 36
    .line 37
    return-object v14
.end method
