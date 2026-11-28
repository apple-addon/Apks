.class public final Lׅ/lx1;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;
.source "_"


# instance fields
.field public final synthetic x:Lׅ/mx1;


# direct methods
.method public constructor <init>(Lׅ/mx1;[Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/lx1;->x:Lׅ/mx1;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0, v0, p2}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;-><init>(ZZZ[Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/lx1;->x:Lׅ/mx1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/mx1;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p1, p0, Lׅ/lx1;->x:Lׅ/mx1;

    .line 10
    .line 11
    iget-wide p2, p1, Lׅ/mx1;->х:J

    .line 12
    .line 13
    add-long/2addr p2, p5

    .line 14
    iput-wide p2, p1, Lׅ/mx1;->х:J

    .line 15
    .line 16
    iget p2, p1, Lׅ/mx1;->A:I

    .line 17
    .line 18
    const/4 p3, 0x1

    .line 19
    add-int/2addr p2, p3

    .line 20
    iput p2, p1, Lׅ/mx1;->A:I

    .line 21
    .line 22
    rem-int/lit8 p2, p2, 0x18

    .line 23
    .line 24
    if-nez p2, :cond_1

    .line 25
    .line 26
    iget-object p1, p1, Lׅ/mx1;->B:Landroid/os/Handler;

    .line 27
    .line 28
    invoke-virtual {p1, p3}, Landroid/os/Handler;->removeMessages(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lׅ/lx1;->x:Lׅ/mx1;

    .line 32
    .line 33
    iget-object p2, p1, Lׅ/mx1;->B:Landroid/os/Handler;

    .line 34
    .line 35
    iget p4, p1, Lׅ/mx1;->A:I

    .line 36
    .line 37
    iget-wide p5, p1, Lׅ/mx1;->х:J

    .line 38
    .line 39
    const-wide/16 p7, 0x400

    .line 40
    .line 41
    div-long/2addr p5, p7

    .line 42
    long-to-int p6, p5

    .line 43
    invoke-virtual {p2, p3, p4, p6, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 48
    .line 49
    .line 50
    const-wide/16 p1, 0x11

    .line 51
    .line 52
    invoke-static {p1, p2}, Landroid/os/SystemClock;->sleep(J)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return p3
.end method
