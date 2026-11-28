.class public final synthetic LY/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LY/i;

.field public final synthetic b:Lo1/d0;

.field public final synthetic c:Lt1/b;


# direct methods
.method public synthetic constructor <init>(LY/i;Lo1/d0;Lt1/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY/g;->a:LY/i;

    .line 5
    .line 6
    iput-object p2, p0, LY/g;->b:Lo1/d0;

    .line 7
    .line 8
    iput-object p3, p0, LY/g;->c:Lt1/b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LY/g;->b:Lo1/d0;

    .line 2
    .line 3
    iget-object v1, p0, LY/g;->c:Lt1/b;

    .line 4
    .line 5
    iget-object p0, p0, LY/g;->a:LY/i;

    .line 6
    .line 7
    invoke-static {p0, v0, v1}, LY/i;->r2(LY/i;Lo1/d0;Lt1/b;)LU0/d;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz v3, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, LY/i;->L:LO/w;

    .line 14
    .line 15
    iget-wide v0, v2, LO/w;->X:J

    .line 16
    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    invoke-static {v0, v1, v4, v5}, LO1/l;->b(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    const-string p0, "Expected BringIntoViewRequester to not be used before parents are placed."

    .line 26
    .line 27
    invoke-static {p0}, LR/d;->c(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-wide v4, v2, LO/w;->X:J

    .line 31
    .line 32
    const-wide/16 v6, 0x0

    .line 33
    .line 34
    invoke-virtual/range {v2 .. v7}, LO/w;->u2(LU0/d;JJ)J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    const-wide v4, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    xor-long/2addr v0, v4

    .line 44
    invoke-virtual {v3, v0, v1}, LU0/d;->k(J)LU0/d;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return-object p0
.end method
