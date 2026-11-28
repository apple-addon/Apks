.class public LLb/s;
.super LLb/l;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ldb/F;LLb/r;Ldb/v;)V
    .locals 0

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
    invoke-interface/range {p1 .. p1}, LLb/k;->getType()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const-wide/16 v10, 0x0

    .line 16
    .line 17
    const-wide/16 v12, 0x0

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/16 v5, 0x11

    .line 21
    .line 22
    const-wide/16 v6, 0x0

    .line 23
    .line 24
    const-wide/16 v8, 0x0

    .line 25
    .line 26
    move-object v0, v14

    .line 27
    invoke-direct/range {v0 .. v13}, LLb/P;-><init>(Ldb/F;Ljava/lang/String;ZIIJJJJ)V

    .line 28
    .line 29
    .line 30
    return-object v14
.end method
