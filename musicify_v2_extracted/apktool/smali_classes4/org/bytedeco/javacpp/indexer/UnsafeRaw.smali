.class Lorg/bytedeco/javacpp/indexer/UnsafeRaw;
.super Lorg/bytedeco/javacpp/indexer/Raw;
.source "MusicApp"


# static fields
.field protected static final UNSAFE:Lsun/misc/Unsafe;

.field protected static final arrayOffset:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "sun.misc.Unsafe"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "theUnsafe"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "getByte"

    .line 15
    .line 16
    sget-object v4, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 17
    .line 18
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 23
    .line 24
    .line 25
    const-string v3, "getShort"

    .line 26
    .line 27
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 32
    .line 33
    .line 34
    const-string v3, "getInt"

    .line 35
    .line 36
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 41
    .line 42
    .line 43
    const-string v3, "getLong"

    .line 44
    .line 45
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 50
    .line 51
    .line 52
    const-string v3, "getFloat"

    .line 53
    .line 54
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 59
    .line 60
    .line 61
    const-string v3, "getDouble"

    .line 62
    .line 63
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 68
    .line 69
    .line 70
    const-string v3, "getChar"

    .line 71
    .line 72
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 77
    .line 78
    .line 79
    const-string v3, "arrayBaseOffset"

    .line 80
    .line 81
    const-class v4, Ljava/lang/Class;

    .line 82
    .line 83
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 88
    .line 89
    .line 90
    const/4 v1, 0x1

    .line 91
    invoke-virtual {v2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lsun/misc/Unsafe;

    .line 99
    .line 100
    const-class v2, [B

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Lsun/misc/Unsafe;->arrayBaseOffset(Ljava/lang/Class;)I

    .line 103
    .line 104
    .line 105
    move-result v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    int-to-long v2, v0

    .line 107
    move-object v0, v1

    .line 108
    goto :goto_0

    .line 109
    :catch_0
    const-wide/16 v2, 0x0

    .line 110
    .line 111
    :goto_0
    sput-object v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    .line 112
    .line 113
    sput-wide v2, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    .line 114
    .line 115
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/indexer/Raw;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static isAvailable()Z
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method


# virtual methods
.method public getBoolean(J)Z
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getByte(J)B

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public getBoolean([BJ)Z
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getBoolean(Ljava/lang/Object;J)Z

    move-result p0

    return p0
.end method

.method public getByte(J)B
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getByte(J)B

    move-result p0

    return p0
.end method

.method public getByte([BJ)B
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getByte(Ljava/lang/Object;J)B

    move-result p0

    return p0
.end method

.method public getChar(J)C
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getChar(J)C

    move-result p0

    return p0
.end method

.method public getChar([BJ)C
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getChar(Ljava/lang/Object;J)C

    move-result p0

    return p0
.end method

.method public getDouble(J)D
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getDouble(J)D

    move-result-wide p0

    return-wide p0
.end method

.method public getDouble([BJ)D
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getDouble(Ljava/lang/Object;J)D

    move-result-wide p0

    return-wide p0
.end method

.method public getFloat(J)F
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getFloat(J)F

    move-result p0

    return p0
.end method

.method public getFloat([BJ)F
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getFloat(Ljava/lang/Object;J)F

    move-result p0

    return p0
.end method

.method public getInt(J)I
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getInt(J)I

    move-result p0

    return p0
.end method

.method public getInt([BJ)I
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result p0

    return p0
.end method

.method public getLong(J)J
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getLong(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public getLong([BJ)J
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide p0

    return-wide p0
.end method

.method public getShort(J)S
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2}, Lsun/misc/Unsafe;->getShort(J)S

    move-result p0

    return p0
.end method

.method public getShort([BJ)S
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1}, Lsun/misc/Unsafe;->getShort(Ljava/lang/Object;J)S

    move-result p0

    return p0
.end method

.method public putBoolean(JZ)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3}, Lsun/misc/Unsafe;->putByte(JB)V

    return-void
.end method

.method public putBoolean([BJZ)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1, p4}, Lsun/misc/Unsafe;->putBoolean(Ljava/lang/Object;JZ)V

    return-void
.end method

.method public putByte(JB)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3}, Lsun/misc/Unsafe;->putByte(JB)V

    return-void
.end method

.method public putByte([BJB)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1, p4}, Lsun/misc/Unsafe;->putByte(Ljava/lang/Object;JB)V

    return-void
.end method

.method public putChar(JC)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3}, Lsun/misc/Unsafe;->putChar(JC)V

    return-void
.end method

.method public putChar([BJC)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1, p4}, Lsun/misc/Unsafe;->putChar(Ljava/lang/Object;JC)V

    return-void
.end method

.method public putDouble(JD)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3, p4}, Lsun/misc/Unsafe;->putDouble(JD)V

    return-void
.end method

.method public putDouble([BJD)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr p2, v0

    invoke-virtual/range {p0 .. p5}, Lsun/misc/Unsafe;->putDouble(Ljava/lang/Object;JD)V

    return-void
.end method

.method public putFloat(JF)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3}, Lsun/misc/Unsafe;->putFloat(JF)V

    return-void
.end method

.method public putFloat([BJF)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1, p4}, Lsun/misc/Unsafe;->putFloat(Ljava/lang/Object;JF)V

    return-void
.end method

.method public putInt(JI)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3}, Lsun/misc/Unsafe;->putInt(JI)V

    return-void
.end method

.method public putInt([BJI)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1, p4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return-void
.end method

.method public putLong(JJ)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3, p4}, Lsun/misc/Unsafe;->putLong(JJ)V

    return-void
.end method

.method public putLong([BJJ)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr p2, v0

    invoke-virtual/range {p0 .. p5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    return-void
.end method

.method public putShort(JS)V
    .locals 0

    .line 1
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1, p2, p3}, Lsun/misc/Unsafe;->putShort(JS)V

    return-void
.end method

.method public putShort([BJS)V
    .locals 2

    .line 2
    sget-object p0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->arrayOffset:J

    add-long/2addr v0, p2

    invoke-virtual {p0, p1, v0, v1, p4}, Lsun/misc/Unsafe;->putShort(Ljava/lang/Object;JS)V

    return-void
.end method
