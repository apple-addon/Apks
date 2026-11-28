.class public final Laa/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:S = 0x0s

.field public static final b:S = 0x1s

.field public static final c:S = 0x2s

.field public static final d:S = 0x3s

.field public static final e:S = 0x6s

.field public static final f:S = 0xas

.field public static final g:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    const-string v9, ""

    .line 2
    .line 3
    const-string v10, "DotProductNonNormalized"

    .line 4
    .line 5
    const-string v0, "Unknown"

    .line 6
    .line 7
    const-string v1, "Euclidean"

    .line 8
    .line 9
    const-string v2, "Cosine"

    .line 10
    .line 11
    const-string v3, "DotProduct"

    .line 12
    .line 13
    const-string v4, ""

    .line 14
    .line 15
    const-string v5, ""

    .line 16
    .line 17
    const-string v6, "Geo"

    .line 18
    .line 19
    const-string v7, ""

    .line 20
    .line 21
    const-string v8, ""

    .line 22
    .line 23
    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Laa/c;->g:[Ljava/lang/String;

    .line 28
    .line 29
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
    sget-object v0, Laa/c;->g:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p0, v0, p0

    .line 4
    .line 5
    return-object p0
.end method
