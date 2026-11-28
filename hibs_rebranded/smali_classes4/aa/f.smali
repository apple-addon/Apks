.class public final Laa/f;
.super LX9/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Laa/f$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LX9/s;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e(LX9/i;JJ)I
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p3, p4}, LX9/i;->a0(J)V

    .line 9
    .line 10
    .line 11
    const/4 p3, 0x4

    .line 12
    invoke-virtual {p0, p3}, LX9/i;->T(I)V

    .line 13
    .line 14
    .line 15
    long-to-int p2, p1

    .line 16
    invoke-virtual {p0, p2}, LX9/i;->Z(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LX9/i;->S()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method


# virtual methods
.method public c(ILjava/nio/ByteBuffer;)Laa/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Laa/f;->d(ILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public d(ILjava/nio/ByteBuffer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LX9/s;->b(ILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f()J
    .locals 4

    .line 1
    iget-object v0, p0, LX9/s;->b:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/s;->a:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-long v0, v0

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr v0, v2

    .line 16
    return-wide v0
.end method

.method public g()J
    .locals 2

    .line 1
    iget-object v0, p0, LX9/s;->b:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/s;->a:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getLong(I)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method
