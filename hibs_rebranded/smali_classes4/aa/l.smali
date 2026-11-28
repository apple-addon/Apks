.class public final Laa/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:S = 0x1as

.field public static final B:S = 0x1bs

.field public static final C:S = 0x1cs

.field public static final D:S = 0x1ds

.field public static final E:S = 0x1es

.field public static final F:S = 0x1fs

.field public static final G:S = 0x20s

.field public static final H:[Ljava/lang/String;

.field public static final a:S = 0x0s

.field public static final b:S = 0x1s

.field public static final c:S = 0x2s

.field public static final d:S = 0x3s

.field public static final e:S = 0x4s

.field public static final f:S = 0x5s

.field public static final g:S = 0x6s

.field public static final h:S = 0x7s

.field public static final i:S = 0x8s

.field public static final j:S = 0x9s

.field public static final k:S = 0xas

.field public static final l:S = 0xbs

.field public static final m:S = 0xcs

.field public static final n:S = 0xds

.field public static final o:S = 0xes

.field public static final p:S = 0xfs

.field public static final q:S = 0x10s

.field public static final r:S = 0x11s

.field public static final s:S = 0x12s

.field public static final t:S = 0x13s

.field public static final u:S = 0x14s

.field public static final v:S = 0x15s

.field public static final w:S = 0x16s

.field public static final x:S = 0x17s

.field public static final y:S = 0x18s

.field public static final z:S = 0x19s


# direct methods
.method static constructor <clinit>()V
    .locals 33

    .line 1
    const-string v31, "DateVector"

    .line 2
    .line 3
    const-string v32, "DateNanoVector"

    .line 4
    .line 5
    const-string v0, "Unknown"

    .line 6
    .line 7
    const-string v1, "Bool"

    .line 8
    .line 9
    const-string v2, "Byte"

    .line 10
    .line 11
    const-string v3, "Short"

    .line 12
    .line 13
    const-string v4, "Char"

    .line 14
    .line 15
    const-string v5, "Int"

    .line 16
    .line 17
    const-string v6, "Long"

    .line 18
    .line 19
    const-string v7, "Float"

    .line 20
    .line 21
    const-string v8, "Double"

    .line 22
    .line 23
    const-string v9, "String"

    .line 24
    .line 25
    const-string v10, "Date"

    .line 26
    .line 27
    const-string v11, "Relation"

    .line 28
    .line 29
    const-string v12, "DateNano"

    .line 30
    .line 31
    const-string v13, "Flex"

    .line 32
    .line 33
    const-string v14, "Reserved3"

    .line 34
    .line 35
    const-string v15, "Reserved4"

    .line 36
    .line 37
    const-string v16, "Reserved5"

    .line 38
    .line 39
    const-string v17, "Reserved6"

    .line 40
    .line 41
    const-string v18, "Reserved7"

    .line 42
    .line 43
    const-string v19, "Reserved8"

    .line 44
    .line 45
    const-string v20, "Reserved9"

    .line 46
    .line 47
    const-string v21, "Reserved10"

    .line 48
    .line 49
    const-string v22, "BoolVector"

    .line 50
    .line 51
    const-string v23, "ByteVector"

    .line 52
    .line 53
    const-string v24, "ShortVector"

    .line 54
    .line 55
    const-string v25, "CharVector"

    .line 56
    .line 57
    const-string v26, "IntVector"

    .line 58
    .line 59
    const-string v27, "LongVector"

    .line 60
    .line 61
    const-string v28, "FloatVector"

    .line 62
    .line 63
    const-string v29, "DoubleVector"

    .line 64
    .line 65
    const-string v30, "StringVector"

    .line 66
    .line 67
    filled-new-array/range {v0 .. v32}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Laa/l;->H:[Ljava/lang/String;

    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Laa/l;->H:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p0, v0, p0

    .line 4
    .line 5
    return-object p0
.end method
