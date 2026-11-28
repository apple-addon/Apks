.class public LIb/e;
.super LIb/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    new-array v0, v0, [B

    invoke-interface {p1}, Ldb/i;->u()[B

    move-result-object p1

    invoke-direct {p0, v0, p1}, LIb/e;-><init>([B[B)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 3
    const/16 v0, 0x8

    .line 4
    invoke-direct {p0, v0, p1}, LIb/c;-><init>(I[B)V

    return-void
.end method

.method public constructor <init>([B[B)V
    .locals 0

    .line 5
    invoke-static {p1, p2}, LIb/e;->c([B[B)[B

    move-result-object p1

    invoke-direct {p0, p1}, LIb/e;-><init>([B)V

    return-void
.end method

.method public static c([B[B)[B
    .locals 5

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    int-to-long v2, v0

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v2, v3, v1, v0}, LFb/a;->g(J[BI)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    const/4 v4, 0x4

    .line 13
    invoke-static {v2, v3, v1, v4}, LFb/a;->g(J[BI)V

    .line 14
    .line 15
    .line 16
    const/16 v2, 0x8

    .line 17
    .line 18
    invoke-static {p0, v0, v1, v2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    const/16 p0, 0x10

    .line 22
    .line 23
    const/16 v2, 0x20

    .line 24
    .line 25
    invoke-static {p1, v0, v1, p0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method
