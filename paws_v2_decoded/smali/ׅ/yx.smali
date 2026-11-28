.class public final Lׅ/yx;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/Object;

.field public final B:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public В:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/os/Looper;Lׅ/s01;Landroid/media/AudioManager;Lcom/maxmpz/widget/MsgBus;Lׅ/О;)V
    .locals 12

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p3, p0, Lׅ/yx;->B:Ljava/lang/Object;

    .line 24
    new-instance v4, Lׅ/vz0;

    invoke-direct {v4, p0}, Lׅ/vz0;-><init>(Lׅ/yx;)V

    .line 25
    new-instance v9, Lׅ/vz0;

    invoke-direct {v9, p0}, Lׅ/vz0;-><init>(Lׅ/yx;)V

    .line 26
    new-instance v8, Lׅ/gb0;

    .line 27
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance v0, Lׅ/wz0;

    .line 29
    sget-object p3, Lׅ/p20;->Р:Lׅ/mt1;

    .line 30
    iget-boolean v5, p3, Lׅ/hh;->А:Z

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p4

    .line 31
    invoke-direct/range {v0 .. v5}, Lׅ/wz0;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/os/Looper;Landroid/media/AudioManager;Lׅ/vz0;Z)V

    iput-object v0, p0, Lׅ/yx;->А:Ljava/lang/Object;

    .line 32
    new-instance v5, Lׅ/j11;

    move-object v6, p1

    move-object v7, p2

    move-object/from16 v11, p5

    move-object/from16 v10, p6

    invoke-direct/range {v5 .. v11}, Lׅ/j11;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/os/Looper;Lׅ/gb0;Lׅ/vz0;Lׅ/О;Lcom/maxmpz/widget/MsgBus;)V

    iput-object v5, p0, Lׅ/yx;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/zx;Z)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/yx;->B:Ljava/lang/Object;

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz p2, :cond_2

    .line 3
    new-instance p2, Lׅ/q9;

    .line 4
    iget-object p1, p1, Lׅ/zx;->X:Lׅ/q9;

    .line 5
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v2, p2, Lׅ/q9;->B:[Ljava/lang/String;

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    .line 7
    :goto_0
    iget v3, p2, Lׅ/q9;->В:I

    mul-int/lit8 v3, v3, 0x5

    if-ge v2, v3, :cond_0

    .line 8
    iget-object v3, p2, Lׅ/q9;->B:[Ljava/lang/String;

    aput-object v0, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 9
    :cond_0
    iput v1, p2, Lׅ/q9;->В:I

    .line 10
    invoke-virtual {p1}, Lׅ/q9;->getLength()I

    move-result v2

    iput v2, p2, Lׅ/q9;->В:I

    if-lez v2, :cond_1

    mul-int/lit8 v2, v2, 0x5

    .line 11
    new-array v2, v2, [Ljava/lang/String;

    iput-object v2, p2, Lׅ/q9;->B:[Ljava/lang/String;

    const/4 v2, 0x0

    .line 12
    :goto_1
    iget v3, p2, Lׅ/q9;->В:I

    if-ge v2, v3, :cond_1

    .line 13
    iget-object v3, p2, Lׅ/q9;->B:[Ljava/lang/String;

    mul-int/lit8 v4, v2, 0x5

    invoke-virtual {p1, v2}, Lׅ/q9;->getURI(I)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    .line 14
    iget-object v3, p2, Lׅ/q9;->B:[Ljava/lang/String;

    add-int/lit8 v5, v4, 0x1

    invoke-virtual {p1, v2}, Lׅ/q9;->getLocalName(I)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v3, v5

    .line 15
    iget-object v3, p2, Lׅ/q9;->B:[Ljava/lang/String;

    add-int/lit8 v5, v4, 0x2

    invoke-virtual {p1, v2}, Lׅ/q9;->getQName(I)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v3, v5

    .line 16
    iget-object v3, p2, Lׅ/q9;->B:[Ljava/lang/String;

    add-int/lit8 v5, v4, 0x3

    invoke-virtual {p1, v2}, Lׅ/q9;->getType(I)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v3, v5

    .line 17
    iget-object v3, p2, Lׅ/q9;->B:[Ljava/lang/String;

    add-int/lit8 v4, v4, 0x4

    invoke-virtual {p1, v2}, Lׅ/q9;->getValue(I)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 18
    :cond_1
    iput-object p2, p0, Lׅ/yx;->А:Ljava/lang/Object;

    goto :goto_2

    .line 19
    :cond_2
    new-instance p1, Lׅ/q9;

    invoke-direct {p1}, Lׅ/q9;-><init>()V

    iput-object p1, p0, Lׅ/yx;->А:Ljava/lang/Object;

    .line 20
    :goto_2
    iput-object v0, p0, Lׅ/yx;->A:Ljava/lang/Object;

    .line 21
    iput-boolean v1, p0, Lׅ/yx;->В:Z

    return-void
.end method


# virtual methods
.method public В(Lׅ/yx;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yx;->B:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/zx;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/yx;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lׅ/zx;

    .line 8
    .line 9
    iget v0, v0, Lׅ/zx;->A:I

    .line 10
    .line 11
    iget p1, p1, Lׅ/zx;->х:I

    .line 12
    .line 13
    and-int/2addr p1, v0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method
