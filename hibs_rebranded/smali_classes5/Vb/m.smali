.class public LVb/m;
.super LVb/n;
.source "SourceFile"


# instance fields
.field public k:LVb/g;

.field public l:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LVb/n;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x84

    .line 5
    .line 6
    iput v0, p0, LVb/n;->a:I

    .line 7
    .line 8
    const/4 v0, 0x6

    .line 9
    iput v0, p0, LVb/n;->b:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public f(Ljava/io/InputStream;[BI)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LVb/n;->b:I

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, v0}, Ljava/io/InputStream;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, LVb/n;->b:I

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    invoke-static {p2, p3}, LVb/n;->c([BI)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    add-int/lit8 p3, p3, 0x4

    .line 16
    .line 17
    new-instance v0, LVb/g;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v0, v1, p1, v2, v2}, LVb/g;-><init>(LVb/b;IZI)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LVb/m;->k:LVb/g;

    .line 25
    .line 26
    invoke-static {p2, p3}, LVb/n;->b([BI)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput p1, p0, LVb/m;->l:I

    .line 31
    .line 32
    iget p1, p0, LVb/n;->b:I

    .line 33
    .line 34
    return p1

    .line 35
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 36
    .line 37
    const-string p2, "unexpected EOF reading netbios retarget session response"

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public l([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
