.class Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;
.super Lorg/greenrobot/essentials/PrimitiveArrayUtils;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/greenrobot/essentials/PrimitiveArrayUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "UnsafeImpl"
.end annotation


# static fields
.field private static final BIG_ENDIAN:Z

.field private static final BYTE_ARRAY_OFFSET:J

.field private static final CHAR_ARRAY_OFFSET:J

.field private static final UNALIGNED:Z

.field private static final UNSAFE:Lsun/misc/Unsafe;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sput-boolean v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    .line 12
    .line 13
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->initUnaligned()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput-boolean v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNALIGNED:Z

    .line 18
    .line 19
    const-wide/16 v1, 0x0

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->initUnsafe()Lsun/misc/Unsafe;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    const-class v1, [B

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lsun/misc/Unsafe;->arrayBaseOffset(Ljava/lang/Class;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    int-to-long v1, v1

    .line 38
    sput-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    .line 39
    .line 40
    const-class v1, [C

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lsun/misc/Unsafe;->arrayBaseOffset(Ljava/lang/Class;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    int-to-long v0, v0

    .line 47
    sput-wide v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->CHAR_ARRAY_OFFSET:J

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    sput-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    .line 51
    .line 52
    sput-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->CHAR_ARRAY_OFFSET:J

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    sput-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    .line 57
    .line 58
    sput-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    .line 59
    .line 60
    sput-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->CHAR_ARRAY_OFFSET:J

    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/greenrobot/essentials/PrimitiveArrayUtils;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lorg/greenrobot/essentials/PrimitiveArrayUtils$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;-><init>()V

    return-void
.end method

.method public static synthetic access$100()Lsun/misc/Unsafe;
    .locals 1

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    .line 2
    .line 3
    return-object v0
.end method

.method private static guessUnalignedFromOsArch()Z
    .locals 2

    .line 1
    const-string v0, "os.arch"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v1, "^(i[3-6]86|x86(_64)?|x64|amd64)$"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method private static initUnaligned()Z
    .locals 4

    .line 1
    const-string v0, "java.vendor"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v1, "Android"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->guessUnalignedFromOsArch()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    :try_start_0
    const-string v0, "java.nio.Bits"

    .line 23
    .line 24
    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "unaligned"

    .line 34
    .line 35
    new-array v3, v2, [Ljava/lang/Class;

    .line 36
    .line 37
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 43
    .line 44
    .line 45
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 46
    .line 47
    new-array v2, v2, [Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    return v0

    .line 59
    :catchall_0
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->guessUnalignedFromOsArch()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    return v0
.end method

.method private static initUnsafe()Lsun/misc/Unsafe;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-class v1, Lsun/misc/Unsafe;

    .line 3
    .line 4
    const-string v2, "theUnsafe"

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    goto :goto_0

    .line 11
    :catch_0
    :try_start_1
    const-class v1, Lsun/misc/Unsafe;

    .line 12
    .line 13
    const-string v2, "THE_ONE"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lsun/misc/Unsafe;

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    new-array v2, v2, [B

    .line 31
    .line 32
    fill-array-data v2, :array_0

    .line 33
    .line 34
    .line 35
    const-class v3, [B

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Lsun/misc/Unsafe;->arrayBaseOffset(Ljava/lang/Class;)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    int-to-long v3, v3

    .line 42
    invoke-virtual {v1, v2, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const v3, -0x35014542    # -8346975.0f

    .line 47
    .line 48
    .line 49
    if-ne v2, v3, :cond_1

    .line 50
    .line 51
    sget-boolean v2, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    .line 52
    .line 53
    if-eqz v2, :cond_0

    .line 54
    .line 55
    return-object v1

    .line 56
    :cond_0
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 57
    .line 58
    const-string v2, "Big endian confusion"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const v3, -0x41450136

    .line 65
    .line 66
    .line 67
    if-ne v2, v3, :cond_3

    .line 68
    .line 69
    sget-boolean v2, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    .line 70
    .line 71
    if-nez v2, :cond_2

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_2
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 75
    .line 76
    const-string v2, "Little endian confusion"

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    .line 80
    .line 81
    :catchall_0
    :cond_3
    :goto_1
    return-object v0

    .line 82
    nop

    .line 83
    :array_0
    .array-data 1
        -0x36t
        -0x2t
        -0x46t
        -0x42t
    .end array-data
.end method


# virtual methods
.method public getIntBE([BI)I
    .locals 5

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    .line 2
    .line 3
    sget-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    .line 4
    .line 5
    int-to-long v3, p2

    .line 6
    add-long/2addr v1, v3

    .line 7
    invoke-virtual {v0, p1, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    sget-boolean p2, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    return p1

    .line 16
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public getIntLE([BI)I
    .locals 5

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    int-to-long v3, p2

    add-long/2addr v1, v3

    invoke-virtual {v0, p1, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result p1

    .line 2
    sget-boolean p2, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    if-eqz p2, :cond_0

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p1

    :cond_0
    return p1
.end method

.method public getIntLE([CI)I
    .locals 5

    .line 4
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    sget-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->CHAR_ARRAY_OFFSET:J

    shl-int/lit8 p2, p2, 0x2

    int-to-long v3, p2

    add-long/2addr v1, v3

    invoke-virtual {v0, p1, v1, v2}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result p1

    .line 5
    sget-boolean p2, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    if-eqz p2, :cond_0

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->reverseBytes(I)I

    move-result p1

    :cond_0
    return p1
.end method

.method public getLongBE([BI)J
    .locals 5

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    .line 2
    .line 3
    sget-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    .line 4
    .line 5
    int-to-long v3, p2

    .line 6
    add-long/2addr v1, v3

    .line 7
    invoke-virtual {v0, p1, v1, v2}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    sget-boolean v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-wide p1

    .line 16
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Long;->reverseBytes(J)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    return-wide p1
.end method

.method public getLongLE([BI)J
    .locals 5

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->UNSAFE:Lsun/misc/Unsafe;

    .line 2
    .line 3
    sget-wide v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BYTE_ARRAY_OFFSET:J

    .line 4
    .line 5
    int-to-long v3, p2

    .line 6
    add-long/2addr v1, v3

    .line 7
    invoke-virtual {v0, p1, v1, v2}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    sget-boolean v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->BIG_ENDIAN:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {p1, p2}, Ljava/lang/Long;->reverseBytes(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    :cond_0
    return-wide p1
.end method
