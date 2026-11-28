.class public final synthetic Lׅ/ha2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/t;


# instance fields
.field public final synthetic A:Lׅ/ga2;

.field public final synthetic B:Lׅ/ia2;

.field public final synthetic X:Lׅ/i;


# direct methods
.method public synthetic constructor <init>(Lׅ/ia2;Lׅ/ga2;Lׅ/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ha2;->B:Lׅ/ia2;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ha2;->A:Lׅ/ga2;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ha2;->X:Lׅ/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final В(ZJIILׅ/bh;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget-object p5, p0, Lׅ/ha2;->B:Lׅ/ia2;

    .line 2
    .line 3
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of p7, p6, Lׅ/yg;

    .line 7
    .line 8
    if-nez p7, :cond_0

    .line 9
    .line 10
    invoke-virtual {p6}, Lׅ/bh;->A()Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p7

    .line 14
    iget-object v0, p0, Lׅ/ha2;->A:Lׅ/ga2;

    .line 15
    .line 16
    iput-object p7, v0, Lׅ/ga2;->у:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    iput-wide v1, v0, Lׅ/ga2;->К:J

    .line 23
    .line 24
    iget-object p6, p6, Lׅ/bh;->B:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p6, v0, Lׅ/ga2;->Н:Ljava/lang/String;

    .line 27
    .line 28
    iget-object p6, p0, Lׅ/ha2;->X:Lׅ/i;

    .line 29
    .line 30
    invoke-virtual {p6, p4, p2, p3}, Lׅ/i;->о(IJ)V

    .line 31
    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    invoke-virtual {p5, v0, p1, p1}, Lׅ/ia2;->A(Lׅ/ga2;ZZ)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    return p1
.end method
