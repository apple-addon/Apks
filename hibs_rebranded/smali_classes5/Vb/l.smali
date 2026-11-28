.class public LVb/l;
.super LVb/n;
.source "SourceFile"


# instance fields
.field public k:LVb/b;

.field public l:LVb/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LVb/n;-><init>()V

    .line 2
    new-instance v0, LVb/b;

    invoke-direct {v0}, LVb/b;-><init>()V

    iput-object v0, p0, LVb/l;->k:LVb/b;

    .line 3
    new-instance v0, LVb/b;

    invoke-direct {v0}, LVb/b;-><init>()V

    iput-object v0, p0, LVb/l;->l:LVb/b;

    return-void
.end method

.method public constructor <init>(LVb/b;LVb/b;)V
    .locals 1

    .line 4
    invoke-direct {p0}, LVb/n;-><init>()V

    const/16 v0, 0x81

    .line 5
    iput v0, p0, LVb/n;->a:I

    .line 6
    iput-object p1, p0, LVb/l;->k:LVb/b;

    .line 7
    iput-object p2, p0, LVb/l;->l:LVb/b;

    return-void
.end method


# virtual methods
.method public f(Ljava/io/InputStream;[BI)I
    .locals 1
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
    iget-object p1, p0, LVb/l;->k:LVb/b;

    .line 12
    .line 13
    invoke-virtual {p1, p2, p3}, LVb/b;->b([BI)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    add-int/2addr p1, p3

    .line 18
    iget-object v0, p0, LVb/l;->l:LVb/b;

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, LVb/b;->b([BI)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    add-int/2addr p1, p2

    .line 25
    sub-int/2addr p1, p3

    .line 26
    return p1

    .line 27
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 28
    .line 29
    const-string p2, "invalid session request wire format"

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public l([BI)I
    .locals 2

    .line 1
    iget-object v0, p0, LVb/l;->k:LVb/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LVb/b;->d([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    iget-object v1, p0, LVb/l;->l:LVb/b;

    .line 9
    .line 10
    invoke-virtual {v1, p1, v0}, LVb/b;->d([BI)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    add-int/2addr v0, p1

    .line 15
    sub-int/2addr v0, p2

    .line 16
    return v0
.end method
