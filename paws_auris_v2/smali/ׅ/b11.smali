.class public abstract Lׅ/b11;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Z

.field public static final B:Z

.field public static final А:Z

.field public static final В:Z

.field public static final Х:Z

.field public static final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/16 v3, 0x23

    .line 6
    .line 7
    if-lt v0, v3, :cond_0

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    :goto_0
    sput-boolean v4, Lׅ/b11;->В:Z

    .line 13
    .line 14
    const/16 v4, 0x21

    .line 15
    .line 16
    if-gt v4, v0, :cond_1

    .line 17
    .line 18
    if-ge v0, v3, :cond_1

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v4, 0x0

    .line 23
    :goto_1
    sput-boolean v4, Lׅ/b11;->B:Z

    .line 24
    .line 25
    const/16 v4, 0x17

    .line 26
    .line 27
    if-gt v4, v0, :cond_2

    .line 28
    .line 29
    const/16 v4, 0x1f

    .line 30
    .line 31
    if-ge v0, v4, :cond_2

    .line 32
    .line 33
    sget-boolean v4, Lׅ/p31;->В:Z

    .line 34
    .line 35
    if-nez v4, :cond_2

    .line 36
    .line 37
    sget-boolean v4, Lׅ/p31;->Н:Z

    .line 38
    .line 39
    if-nez v4, :cond_2

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/4 v4, 0x0

    .line 44
    :goto_2
    sput-boolean v4, Lׅ/b11;->А:Z

    .line 45
    .line 46
    if-lt v0, v3, :cond_3

    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    const/4 v4, 0x0

    .line 51
    :goto_3
    sput-boolean v4, Lׅ/b11;->A:Z

    .line 52
    .line 53
    sget-boolean v4, Lׅ/p31;->В:Z

    .line 54
    .line 55
    if-eqz v4, :cond_4

    .line 56
    .line 57
    const/16 v4, 0x1e

    .line 58
    .line 59
    if-lt v0, v4, :cond_4

    .line 60
    .line 61
    const/4 v4, 0x1

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    const/4 v4, 0x0

    .line 64
    :goto_4
    sput-boolean v4, Lׅ/b11;->х:Z

    .line 65
    .line 66
    if-lt v0, v3, :cond_5

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_5
    const/4 v1, 0x0

    .line 70
    :goto_5
    sput-boolean v1, Lׅ/b11;->Х:Z

    .line 71
    .line 72
    return-void
.end method
