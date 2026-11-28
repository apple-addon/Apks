.class public final Landroidx/core/view/G;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/G$a;,
        Landroidx/core/view/G$b;
    }
.end annotation


# static fields
.field public static final a:I = -0x1

.field public static final b:I = 0x0

.field public static final c:I = 0x1

.field public static final d:I = 0x3

.field public static final e:I = 0x4

.field public static final f:I = 0x6

.field public static final g:I = 0x3

.field public static final h:I = 0x7

.field public static final i:I = 0x8

.field public static final j:I = 0x9

.field public static final k:I = 0xc

.field public static final l:I = 0xd

.field public static final m:I = 0x10

.field public static final n:I = 0x11

.field public static final o:I = 0x15

.field public static final p:I = 0x16

.field public static final q:I = 0x17

.field public static final r:I = 0x18

.field public static final s:I = 0x19

.field public static final t:I = 0x1a

.field public static final u:I = 0x1b

.field public static final v:I = 0x0
    .annotation build Lf/m0;
    .end annotation
.end field

.field public static final w:I = 0x1b
    .annotation build Lf/m0;
    .end annotation
.end field

.field public static final x:I = 0x1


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

.method public static a(I)I
    .locals 6

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x22

    .line 8
    .line 9
    const/4 v3, 0x4

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x6

    .line 12
    if-ge v1, v2, :cond_1

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_0
    const/4 p0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    const/4 p0, 0x4

    .line 21
    goto :goto_0

    .line 22
    :pswitch_2
    const/4 p0, 0x6

    .line 23
    :cond_1
    :goto_0
    const/16 v2, 0x1e

    .line 24
    .line 25
    if-ge v1, v2, :cond_4

    .line 26
    .line 27
    const/16 v2, 0xc

    .line 28
    .line 29
    if-eq p0, v2, :cond_3

    .line 30
    .line 31
    const/16 v2, 0xd

    .line 32
    .line 33
    if-eq p0, v2, :cond_2

    .line 34
    .line 35
    const/16 v2, 0x10

    .line 36
    .line 37
    if-eq p0, v2, :cond_3

    .line 38
    .line 39
    const/16 v2, 0x11

    .line 40
    .line 41
    if-eq p0, v2, :cond_5

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const/4 v4, 0x6

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    const/4 v4, 0x1

    .line 47
    goto :goto_2

    .line 48
    :cond_4
    :goto_1
    move v4, p0

    .line 49
    :cond_5
    :goto_2
    const/16 p0, 0x1b

    .line 50
    .line 51
    if-ge v1, p0, :cond_6

    .line 52
    .line 53
    const/4 p0, 0x7

    .line 54
    if-eq v4, p0, :cond_7

    .line 55
    .line 56
    const/16 p0, 0x8

    .line 57
    .line 58
    if-eq v4, p0, :cond_7

    .line 59
    .line 60
    const/16 p0, 0x9

    .line 61
    .line 62
    if-eq v4, p0, :cond_7

    .line 63
    .line 64
    :cond_6
    move v0, v4

    .line 65
    :cond_7
    const/16 p0, 0x17

    .line 66
    .line 67
    if-ge v1, p0, :cond_8

    .line 68
    .line 69
    if-eq v0, v5, :cond_9

    .line 70
    .line 71
    :cond_8
    move v3, v0

    .line 72
    :cond_9
    return v3

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
