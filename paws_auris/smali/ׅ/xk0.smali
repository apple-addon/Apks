.class public abstract Lׅ/xk0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:I

.field public static final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget v0, Lׅ/s41;->о:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/16 v3, 0x100

    .line 7
    .line 8
    if-ge v0, v3, :cond_0

    .line 9
    .line 10
    const/4 v4, 0x4

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 v4, 0x18

    .line 13
    .line 14
    :goto_0
    const/high16 v5, 0x100000

    .line 15
    .line 16
    mul-int v4, v4, v5

    .line 17
    .line 18
    sput v4, Lׅ/xk0;->В:I

    .line 19
    .line 20
    if-ge v0, v3, :cond_2

    .line 21
    .line 22
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    if-lt v0, v1, :cond_1

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v2, 0x1

    .line 29
    :cond_2
    :goto_1
    mul-int v2, v2, v5

    .line 30
    .line 31
    sput v2, Lׅ/xk0;->B:I

    .line 32
    .line 33
    return-void
.end method
