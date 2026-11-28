.class public abstract Lׅ/a01;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:I

.field public static final B:I

.field public static final А:I

.field public static final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x3e8

    .line 4
    .line 5
    const/16 v2, 0x22

    .line 6
    .line 7
    if-lt v0, v2, :cond_0

    .line 8
    .line 9
    const/16 v3, 0x3e8

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 v3, 0x1f4

    .line 13
    .line 14
    :goto_0
    sput v3, Lׅ/a01;->В:I

    .line 15
    .line 16
    if-lt v0, v2, :cond_1

    .line 17
    .line 18
    const/16 v3, 0x7d0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/16 v3, 0x3e8

    .line 22
    .line 23
    :goto_1
    sput v3, Lׅ/a01;->B:I

    .line 24
    .line 25
    sget-boolean v3, Lׅ/p31;->В:Z

    .line 26
    .line 27
    if-nez v3, :cond_3

    .line 28
    .line 29
    if-lt v0, v2, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/16 v0, 0x3e8

    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_3
    :goto_2
    const/16 v0, 0xbb8

    .line 36
    .line 37
    :goto_3
    sput v0, Lׅ/a01;->А:I

    .line 38
    .line 39
    sget-boolean v0, Lׅ/r9;->В:Z

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_4
    const/16 v1, 0x15e

    .line 45
    .line 46
    :goto_4
    sput v1, Lׅ/a01;->A:I

    .line 47
    .line 48
    return-void
.end method
