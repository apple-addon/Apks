.class public Lcom/kyleduo/switchbutton/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:I = 0x101009e

.field public static final b:I = 0x10100a0

.field public static final c:I = 0x10100a7


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(I)Landroid/content/res/ColorStateList;
    .locals 13

    .line 1
    const v0, -0x101009e

    .line 2
    .line 3
    .line 4
    const v1, 0x10100a0

    .line 5
    .line 6
    .line 7
    filled-new-array {v0, v1}, [I

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    filled-new-array {v0}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v3, 0x10100a7

    .line 16
    .line 17
    .line 18
    filled-new-array {v1, v3}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    const v5, -0x10100a0

    .line 23
    .line 24
    .line 25
    filled-new-array {v5, v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    filled-new-array {v1}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    filled-new-array {v5}, [I

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const/4 v6, 0x6

    .line 38
    new-array v6, v6, [[I

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    aput-object v2, v6, v7

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    aput-object v0, v6, v2

    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    aput-object v4, v6, v0

    .line 48
    .line 49
    const/4 v0, 0x3

    .line 50
    aput-object v3, v6, v0

    .line 51
    .line 52
    const/4 v0, 0x4

    .line 53
    aput-object v1, v6, v0

    .line 54
    .line 55
    const/4 v0, 0x5

    .line 56
    aput-object v5, v6, v0

    .line 57
    .line 58
    const/high16 v0, -0x1f000000

    .line 59
    .line 60
    sub-int v7, p0, v0

    .line 61
    .line 62
    const/high16 v0, -0x30000000

    .line 63
    .line 64
    sub-int v11, p0, v0

    .line 65
    .line 66
    const/high16 v10, 0x20000000

    .line 67
    .line 68
    const/high16 v12, 0x20000000

    .line 69
    .line 70
    const/high16 v8, 0x10000000

    .line 71
    .line 72
    move v9, v11

    .line 73
    filled-new-array/range {v7 .. v12}, [I

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 78
    .line 79
    invoke-direct {v0, v6, p0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 80
    .line 81
    .line 82
    return-object v0
.end method

.method public static b(I)Landroid/content/res/ColorStateList;
    .locals 13

    .line 1
    const v0, -0x101009e

    .line 2
    .line 3
    .line 4
    const v1, 0x10100a0

    .line 5
    .line 6
    .line 7
    filled-new-array {v0, v1}, [I

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    filled-new-array {v0}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v3, 0x10100a7

    .line 16
    .line 17
    .line 18
    const v4, -0x10100a0

    .line 19
    .line 20
    .line 21
    filled-new-array {v3, v4}, [I

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    filled-new-array {v3, v1}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    filled-new-array {v1}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    filled-new-array {v4}, [I

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    const/4 v6, 0x6

    .line 38
    new-array v6, v6, [[I

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    aput-object v2, v6, v7

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    aput-object v0, v6, v2

    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    aput-object v5, v6, v0

    .line 48
    .line 49
    const/4 v0, 0x3

    .line 50
    aput-object v3, v6, v0

    .line 51
    .line 52
    const/4 v0, 0x4

    .line 53
    aput-object v1, v6, v0

    .line 54
    .line 55
    const/4 v0, 0x5

    .line 56
    aput-object v4, v6, v0

    .line 57
    .line 58
    const/high16 v0, -0x56000000

    .line 59
    .line 60
    sub-int v7, p0, v0

    .line 61
    .line 62
    const/high16 v0, -0x67000000

    .line 63
    .line 64
    sub-int v10, p0, v0

    .line 65
    .line 66
    const/high16 v0, -0x1000000

    .line 67
    .line 68
    or-int v11, p0, v0

    .line 69
    .line 70
    const v12, -0x111112

    .line 71
    .line 72
    .line 73
    const v8, -0x454546

    .line 74
    .line 75
    .line 76
    move v9, v10

    .line 77
    filled-new-array/range {v7 .. v12}, [I

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 82
    .line 83
    invoke-direct {v0, v6, p0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method
