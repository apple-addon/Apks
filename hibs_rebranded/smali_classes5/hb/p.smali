.class public Lhb/p;
.super Lhb/w$e;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lhb/w$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lhb/w$h;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x1f6

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, v1, v0}, Lhb/w$e;-><init>(Ljava/lang/String;Ljava/lang/String;ILib/e;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Lgb/g;->a:I

    .line 13
    .line 14
    const/4 p1, 0x3

    .line 15
    iput p1, p0, Lgb/g;->b:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public d0()[Lnb/a;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lhb/w$e;->k:Lib/e;

    .line 2
    .line 3
    check-cast v0, Lhb/w$h;

    .line 4
    .line 5
    iget-object v1, v0, Lhb/w$h;->j:[B

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lnb/b;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    iget v0, v0, Lhb/w$h;->i:I

    .line 13
    .line 14
    invoke-direct {v2, v1, v3, v0}, Lnb/b;-><init>([BII)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, Lnb/b;->d()[Lnb/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method
