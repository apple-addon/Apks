.class public LRb/q;
.super LQb/l$a;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQb/f;Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LQb/l$a;-><init>()V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    const-string p2, "\\\\"

    .line 7
    .line 8
    :cond_0
    new-instance v0, LRb/j;

    .line 9
    .line 10
    invoke-direct {v0, p2, p3, p0}, LRb/j;-><init>(Ljava/lang/String;ILRb/q;)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p1, v0}, LQb/f;->i(LQb/g;)V
    :try_end_0
    .catch LQb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-virtual {v0}, LQb/e;->a()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const v2, 0x1c010002

    .line 23
    .line 24
    .line 25
    if-ne v1, v2, :cond_1

    .line 26
    .line 27
    new-instance v0, LRb/i;

    .line 28
    .line 29
    invoke-direct {v0, p2, p3, p0}, LRb/i;-><init>(Ljava/lang/String;ILRb/q;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, LQb/f;->i(LQb/g;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :cond_1
    throw v0
.end method


# virtual methods
.method public c()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method
