.class public final Lׅ/h00;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public B:I

.field public А:I

.field public В:I

.field public Х:Ljava/lang/Object;

.field public х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lׅ/ft0;IIILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 3
    iput p2, p0, Lׅ/h00;->В:I

    .line 4
    iput p3, p0, Lׅ/h00;->B:I

    .line 5
    iput p4, p0, Lׅ/h00;->А:I

    .line 6
    iput-object p5, p0, Lׅ/h00;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/ru0;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 8
    iput v0, p0, Lׅ/h00;->В:I

    .line 9
    iput-object p1, p0, Lׅ/h00;->A:Ljava/lang/Object;

    .line 10
    iput-object p1, p0, Lׅ/h00;->х:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lׅ/h00;->В:I

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/h00;->A:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Lׅ/ru0;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/h00;->х:Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lׅ/h00;->А:I

    .line 12
    .line 13
    return-void
.end method

.method public А()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/h00;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ru0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ru0;->B:Lׅ/r42;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/r42;->B()Lׅ/pu0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x6

    .line 12
    invoke-virtual {v0, v1}, Lׅ/dz1;->В(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v3, v0, Lׅ/dz1;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    iget v0, v0, Lׅ/dz1;->В:I

    .line 24
    .line 25
    add-int/2addr v1, v0

    .line 26
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->get(I)B

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    return v2

    .line 33
    :cond_0
    iget v0, p0, Lׅ/h00;->B:I

    .line 34
    .line 35
    const v1, 0xfe0f

    .line 36
    .line 37
    .line 38
    if-ne v0, v1, :cond_1

    .line 39
    .line 40
    return v2

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    return v0
.end method

.method public В()Landroid/media/VolumeProvider;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/h00;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/media/VolumeProvider;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    new-instance v2, Lׅ/k92;

    .line 14
    .line 15
    iget v4, p0, Lׅ/h00;->В:I

    .line 16
    .line 17
    iget v5, p0, Lׅ/h00;->B:I

    .line 18
    .line 19
    iget v6, p0, Lׅ/h00;->А:I

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/h00;->A:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v7, v0

    .line 24
    check-cast v7, Ljava/lang/String;

    .line 25
    .line 26
    move-object v3, p0

    .line 27
    invoke-direct/range {v2 .. v7}, Lׅ/k92;-><init>(Lׅ/h00;IIILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iput-object v2, v3, Lׅ/h00;->х:Ljava/lang/Object;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v3, p0

    .line 34
    new-instance v0, Lׅ/r11;

    .line 35
    .line 36
    iget v1, v3, Lׅ/h00;->В:I

    .line 37
    .line 38
    iget v2, v3, Lׅ/h00;->B:I

    .line 39
    .line 40
    iget v4, v3, Lׅ/h00;->А:I

    .line 41
    .line 42
    invoke-direct {v0, p0, v1, v2, v4}, Lׅ/r11;-><init>(Lׅ/h00;III)V

    .line 43
    .line 44
    .line 45
    iput-object v0, v3, Lׅ/h00;->х:Ljava/lang/Object;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object v3, p0

    .line 49
    :goto_0
    iget-object v0, v3, Lׅ/h00;->х:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Landroid/media/VolumeProvider;

    .line 52
    .line 53
    return-object v0
.end method
