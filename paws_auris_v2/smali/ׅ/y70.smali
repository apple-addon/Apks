.class public abstract Lׅ/y70;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Z

.field public static final B:Z

.field public static final А:Z

.field public static final В:I

.field public static final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x1b

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-gt v1, v2, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    sput-boolean v2, Lׅ/y70;->B:Z

    .line 15
    .line 16
    const/16 v2, 0x1c

    .line 17
    .line 18
    if-lt v1, v2, :cond_1

    .line 19
    .line 20
    const/4 v5, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v5, 0x0

    .line 23
    :goto_1
    sput-boolean v5, Lׅ/y70;->х:Z

    .line 24
    .line 25
    const/16 v5, 0x1a

    .line 26
    .line 27
    if-ge v1, v5, :cond_3

    .line 28
    .line 29
    const/16 v5, 0x18

    .line 30
    .line 31
    if-lt v1, v5, :cond_2

    .line 32
    .line 33
    sget-boolean v5, Lׅ/p31;->В:Z

    .line 34
    .line 35
    if-nez v5, :cond_2

    .line 36
    .line 37
    const-string v5, "samsung"

    .line 38
    .line 39
    invoke-virtual {v5, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/4 v0, 0x0

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    :goto_2
    const/4 v0, 0x1

    .line 49
    :goto_3
    sput-boolean v0, Lׅ/y70;->А:Z

    .line 50
    .line 51
    if-lt v1, v2, :cond_4

    .line 52
    .line 53
    sget-boolean v0, Lׅ/p31;->H:Z

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    goto :goto_4

    .line 59
    :cond_4
    const/4 v0, 0x0

    .line 60
    :goto_4
    sput-boolean v0, Lׅ/y70;->A:Z

    .line 61
    .line 62
    if-lt v1, v2, :cond_5

    .line 63
    .line 64
    const/4 v3, 0x1

    .line 65
    :cond_5
    sput v3, Lׅ/y70;->В:I

    .line 66
    .line 67
    return-void
.end method
