.class public final Lcom/maxmpz/widget/player/AnimTimeHelper;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lcom/maxmpz/widget/player/AnimTimeHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/player/AnimTimeHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/widget/player/AnimTimeHelper;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/player/AnimTimeHelper;->INSTANCE:Lcom/maxmpz/widget/player/AnimTimeHelper;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final calcAnimTime(F)F
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, v0}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    move-result p0

    return p0
.end method

.method public static final calcAnimTime(FZ)F
    .locals 5

    const/4 v0, 0x0

    cmpg-float v0, p0, v0

    if-nez v0, :cond_0

    goto :goto_2

    .line 2
    :cond_0
    sget-object v0, Lׅ/q20;->p0:Lׅ/zf0;

    .line 3
    sget-object v1, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    const/4 v2, 0x2

    .line 4
    invoke-static {v1, v2}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    move-result v3

    const/4 v4, 0x1

    if-lt v3, v4, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-static {v1, v4}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    move-result v1

    const/4 v3, 0x4

    if-ne v1, v3, :cond_2

    .line 6
    :goto_0
    iget v0, v0, Lׅ/zf0;->А:I

    goto :goto_1

    .line 7
    :cond_2
    iget v0, v0, Lׅ/zf0;->B:I

    :goto_1
    const v1, 0x3f19999a    # 0.6f

    if-eqz v0, :cond_4

    if-eq v0, v2, :cond_3

    :goto_2
    return p0

    :cond_3
    mul-float p0, p0, v1

    return p0

    :cond_4
    if-eqz p1, :cond_5

    const p0, 0x3a83126f    # 0.001f

    return p0

    :cond_5
    mul-float p0, p0, v1

    return p0
.end method

.method public static final В(I)I
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_2

    .line 4
    :cond_0
    sget-object v0, Lׅ/q20;->p0:Lׅ/zf0;

    .line 5
    .line 6
    sget-object v1, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-static {v1, v2}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x1

    .line 14
    if-lt v3, v4, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-static {v1, v4}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v3, 0x4

    .line 22
    if-ne v1, v3, :cond_2

    .line 23
    .line 24
    :goto_0
    iget v0, v0, Lׅ/zf0;->А:I

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget v0, v0, Lׅ/zf0;->B:I

    .line 28
    .line 29
    :goto_1
    if-eqz v0, :cond_4

    .line 30
    .line 31
    if-eq v0, v2, :cond_3

    .line 32
    .line 33
    :goto_2
    return p0

    .line 34
    :cond_3
    int-to-float p0, p0

    .line 35
    const v0, 0x3f19999a    # 0.6f

    .line 36
    .line 37
    .line 38
    mul-float p0, p0, v0

    .line 39
    .line 40
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_4
    return v4
.end method
