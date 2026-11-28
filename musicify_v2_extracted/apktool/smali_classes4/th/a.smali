.class public final Lth/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:[C

.field public static final e:[C

.field public static final f:[I

.field public static final g:[I

.field public static final h:I

.field public static final i:Lth/a;

.field public static final j:Lth/a;


# instance fields
.field public final a:Z

.field public final b:[C

.field public final c:[I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lth/a;->d:[C

    .line 8
    .line 9
    const-string v1, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_"

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sput-object v1, Lth/a;->e:[C

    .line 16
    .line 17
    const/16 v1, 0x100

    .line 18
    .line 19
    new-array v2, v1, [I

    .line 20
    .line 21
    sput-object v2, Lth/a;->f:[I

    .line 22
    .line 23
    new-array v1, v1, [I

    .line 24
    .line 25
    sput-object v1, Lth/a;->g:[I

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    const/4 v4, 0x1

    .line 29
    sub-int/2addr v3, v4

    .line 30
    sput v3, Lth/a;->h:I

    .line 31
    .line 32
    const/4 v3, -0x1

    .line 33
    invoke-static {v2, v3}, Ljava/util/Arrays;->fill([II)V

    .line 34
    .line 35
    .line 36
    array-length v3, v2

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static {v2, v5, v1, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    .line 40
    .line 41
    array-length v0, v0

    .line 42
    move v1, v5

    .line 43
    :goto_0
    if-ge v1, v0, :cond_0

    .line 44
    .line 45
    sget-object v2, Lth/a;->f:[I

    .line 46
    .line 47
    sget-object v3, Lth/a;->d:[C

    .line 48
    .line 49
    aget-char v3, v3, v1

    .line 50
    .line 51
    aput v1, v2, v3

    .line 52
    .line 53
    sget-object v2, Lth/a;->g:[I

    .line 54
    .line 55
    sget-object v3, Lth/a;->e:[C

    .line 56
    .line 57
    aget-char v3, v3, v1

    .line 58
    .line 59
    aput v1, v2, v3

    .line 60
    .line 61
    add-int/lit8 v1, v1, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object v0, Lth/a;->f:[I

    .line 65
    .line 66
    const/16 v1, 0x3d

    .line 67
    .line 68
    aput v5, v0, v1

    .line 69
    .line 70
    sget-object v0, Lth/a;->g:[I

    .line 71
    .line 72
    aput v5, v0, v1

    .line 73
    .line 74
    new-instance v0, Lth/a;

    .line 75
    .line 76
    invoke-direct {v0, v5}, Lth/a;-><init>(Z)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lth/a;->i:Lth/a;

    .line 80
    .line 81
    new-instance v0, Lth/a;

    .line 82
    .line 83
    invoke-direct {v0, v4}, Lth/a;-><init>(Z)V

    .line 84
    .line 85
    .line 86
    sput-object v0, Lth/a;->j:Lth/a;

    .line 87
    .line 88
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lth/a;->a:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    sget-object v0, Lth/a;->e:[C

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v0, Lth/a;->d:[C

    .line 12
    .line 13
    :goto_0
    iput-object v0, p0, Lth/a;->b:[C

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    sget-object p1, Lth/a;->g:[I

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    sget-object p1, Lth/a;->f:[I

    .line 21
    .line 22
    :goto_1
    iput-object p1, p0, Lth/a;->c:[I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(C)I
    .locals 2

    .line 1
    sget v0, Lth/a;->h:I

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lth/a;->c:[I

    .line 8
    .line 9
    aget v0, v0, p1

    .line 10
    .line 11
    :goto_0
    if-gez v0, :cond_2

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "Illegal "

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-boolean p0, p0, Lth/a;->a:Z

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    const-string p0, "base64url"

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const-string p0, "base64"

    .line 28
    .line 29
    :goto_1
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, " character: \'"

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p0, "\'"

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    new-instance p1, Lth/f;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_2
    return v0
.end method
