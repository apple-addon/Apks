.class public LIb/b;
.super LIb/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-static {p1}, LIb/b;->c(I)[B

    move-result-object p1

    invoke-direct {p0, p1}, LIb/b;-><init>([B)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0, p1}, LIb/c;-><init>(I[B)V

    return-void
.end method

.method public static c(I)[B
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    int-to-long v1, p0

    .line 5
    const/4 p0, 0x0

    .line 6
    invoke-static {v1, v2, v0, p0}, LFb/a;->g(J[BI)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public d()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LIb/c;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, LFb/a;->b([BI)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method
