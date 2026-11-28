.class public LZ5/d$a;
.super Lokio/ForwardingSink;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ5/d;->e(Lokio/Sink;)Lokio/Sink;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:J

.field public b:J

.field public final synthetic c:LZ5/d;


# direct methods
.method public constructor <init>(LZ5/d;Lokio/Sink;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ5/d$a;->c:LZ5/d;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lokio/ForwardingSink;-><init>(Lokio/Sink;)V

    .line 4
    .line 5
    .line 6
    const-wide/16 p1, 0x0

    .line 7
    .line 8
    iput-wide p1, p0, LZ5/d$a;->a:J

    .line 9
    .line 10
    iput-wide p1, p0, LZ5/d$a;->b:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public write(Lokio/Buffer;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Lokio/ForwardingSink;->write(Lokio/Buffer;J)V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, LZ5/d$a;->a:J

    .line 5
    .line 6
    add-long/2addr v0, p2

    .line 7
    iput-wide v0, p0, LZ5/d$a;->a:J

    .line 8
    .line 9
    iget-wide p1, p0, LZ5/d$a;->b:J

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    cmp-long p3, p1, v0

    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LZ5/d$a;->c:LZ5/d;

    .line 18
    .line 19
    invoke-virtual {p1}, LZ5/d;->contentLength()J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    iput-wide p1, p0, LZ5/d$a;->b:J

    .line 24
    .line 25
    :cond_0
    iget-wide p1, p0, LZ5/d$a;->a:J

    .line 26
    .line 27
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1, p2}, Lja/l;->f4(Lja/J;)Lja/l;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance p2, LZ5/d$a$a;

    .line 44
    .line 45
    invoke-direct {p2, p0}, LZ5/d$a$a;-><init>(LZ5/d$a;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lja/l;->Z5(Lra/g;)Loa/c;

    .line 49
    .line 50
    .line 51
    return-void
.end method
