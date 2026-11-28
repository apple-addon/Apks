.class public LIb/g;
.super LIb/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 3
    invoke-static {p1, p2}, LIb/g;->c(J)[B

    move-result-object p1

    invoke-direct {p0, p1}, LIb/g;-><init>([B)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-direct {p0, v0, p1}, LIb/c;-><init>(I[B)V

    return-void
.end method

.method public static c(J)[B
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p0, p1, v0, v1}, LFb/a;->h(J[BI)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public d()J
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
    invoke-static {v0, v1}, LFb/a;->c([BI)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method
