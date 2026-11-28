.class public final Lׅ/e;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/t;


# instance fields
.field public final A:I

.field public final B:Landroid/os/Handler;

.field public final X:Lׅ/i;

.field public final x:Lׅ/t;


# direct methods
.method public constructor <init>(Lׅ/t;Lׅ/i;Landroid/os/Handler;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lׅ/e;->B:Landroid/os/Handler;

    .line 5
    .line 6
    iput p4, p0, Lׅ/e;->A:I

    .line 7
    .line 8
    iput-object p2, p0, Lׅ/e;->X:Lׅ/i;

    .line 9
    .line 10
    iput-object p1, p0, Lׅ/e;->x:Lׅ/t;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final X(ZJIILׅ/ah;Ljava/lang/Object;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/e;->x:Lׅ/t;

    .line 2
    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move v4, p4

    .line 6
    move v5, p5

    .line 7
    move-object v6, p6

    .line 8
    move-object v7, p7

    .line 9
    invoke-interface/range {v0 .. v7}, Lׅ/t;->X(ZJIILׅ/ah;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final В(Landroid/os/Message;)V
    .locals 10

    .line 1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/f;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/f;->В:Lׅ/q;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, p1, Lׅ/f;->В:Lׅ/q;

    .line 11
    .line 12
    iput-object v1, p1, Lׅ/f;->B:Lׅ/i;

    .line 13
    .line 14
    iget-object v8, v0, Lׅ/q;->Х:Lׅ/ah;

    .line 15
    .line 16
    if-eqz v8, :cond_0

    .line 17
    .line 18
    iget-wide v4, v0, Lׅ/q;->B:J

    .line 19
    .line 20
    iget v6, v0, Lׅ/q;->А:I

    .line 21
    .line 22
    iget v7, v0, Lׅ/q;->A:I

    .line 23
    .line 24
    iget-object v9, v0, Lׅ/q;->х:Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v2, p0, Lׅ/e;->x:Lׅ/t;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-interface/range {v2 .. v9}, Lׅ/t;->X(ZJIILׅ/ah;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/e;->X:Lׅ/i;

    .line 36
    .line 37
    invoke-virtual {p1, v8}, Lׅ/i;->О(Lׅ/ah;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
