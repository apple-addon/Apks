.class public Lorg/greenrobot/essentials/DateUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/greenrobot/essentials/DateUtils$DefaultCalendarThreadLocal;
    }
.end annotation


# static fields
.field private static calendarThreadLocal:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/util/Calendar;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lorg/greenrobot/essentials/DateUtils$DefaultCalendarThreadLocal;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/greenrobot/essentials/DateUtils$DefaultCalendarThreadLocal;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lorg/greenrobot/essentials/DateUtils;->calendarThreadLocal:Ljava/lang/ThreadLocal;

    .line 7
    .line 8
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

.method public static addDays(JI)J
    .locals 1

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/DateUtils;->calendarThreadLocal:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Calendar;

    .line 2
    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/4 p0, 0x6

    .line 3
    invoke-virtual {v0, p0, p2}, Ljava/util/Calendar;->add(II)V

    .line 4
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method public static addDays(Ljava/util/Calendar;I)V
    .locals 1

    const/4 v0, 0x6

    .line 5
    invoke-virtual {p0, v0, p1}, Ljava/util/Calendar;->add(II)V

    return-void
.end method

.method public static getDayAsReadableInt(J)I
    .locals 1

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/DateUtils;->calendarThreadLocal:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Calendar;

    .line 2
    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 3
    invoke-static {v0}, Lorg/greenrobot/essentials/DateUtils;->getDayAsReadableInt(Ljava/util/Calendar;)I

    move-result p0

    return p0
.end method

.method public static getDayAsReadableInt(Ljava/util/Calendar;)I
    .locals 3

    const/4 v0, 0x5

    .line 4
    invoke-virtual {p0, v0}, Ljava/util/Calendar;->get(I)I

    move-result v0

    const/4 v1, 0x2

    .line 5
    invoke-virtual {p0, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/4 v2, 0x1

    add-int/2addr v1, v2

    .line 6
    invoke-virtual {p0, v2}, Ljava/util/Calendar;->get(I)I

    move-result p0

    mul-int/lit16 p0, p0, 0x2710

    mul-int/lit8 v1, v1, 0x64

    add-int/2addr p0, v1

    add-int/2addr p0, v0

    return p0
.end method

.method public static getDayDifference(JJ)I
    .locals 0

    .line 1
    sub-long/2addr p2, p0

    .line 2
    const-wide/16 p0, 0x3e8

    .line 3
    .line 4
    div-long/2addr p2, p0

    .line 5
    const-wide/16 p0, 0x3c

    .line 6
    .line 7
    div-long/2addr p2, p0

    .line 8
    div-long/2addr p2, p0

    .line 9
    const-wide/16 p0, 0x18

    .line 10
    .line 11
    div-long/2addr p2, p0

    .line 12
    long-to-int p0, p2

    .line 13
    return p0
.end method

.method public static getDayDifferenceOfReadableInts(II)I
    .locals 2

    .line 1
    invoke-static {p0}, Lorg/greenrobot/essentials/DateUtils;->getTimeFromDayReadableInt(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1}, Lorg/greenrobot/essentials/DateUtils;->getTimeFromDayReadableInt(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    sub-long/2addr p0, v0

    .line 10
    const-wide/16 v0, 0x3e8

    .line 11
    .line 12
    div-long/2addr p0, v0

    .line 13
    const-wide/16 v0, 0x3c

    .line 14
    .line 15
    div-long/2addr p0, v0

    .line 16
    div-long/2addr p0, v0

    .line 17
    long-to-float p0, p0

    .line 18
    const/high16 p1, 0x41c00000    # 24.0f

    .line 19
    .line 20
    div-float/2addr p0, p1

    .line 21
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public static getTimeForDay(III)J
    .locals 1

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/DateUtils;->calendarThreadLocal:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Calendar;

    invoke-static {v0, p0, p1, p2}, Lorg/greenrobot/essentials/DateUtils;->getTimeForDay(Ljava/util/Calendar;III)J

    move-result-wide p0

    return-wide p0
.end method

.method public static getTimeForDay(Ljava/util/Calendar;III)J
    .locals 0

    .line 2
    invoke-virtual {p0}, Ljava/util/Calendar;->clear()V

    add-int/lit8 p2, p2, -0x1

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ljava/util/Calendar;->set(III)V

    .line 4
    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method public static getTimeFromDayReadableInt(I)J
    .locals 2

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/DateUtils;->calendarThreadLocal:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Calendar;

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, Lorg/greenrobot/essentials/DateUtils;->getTimeFromDayReadableInt(Ljava/util/Calendar;II)J

    move-result-wide v0

    return-wide v0
.end method

.method public static getTimeFromDayReadableInt(Ljava/util/Calendar;II)J
    .locals 3

    .line 2
    rem-int/lit8 v0, p1, 0x64

    .line 3
    div-int/lit8 v1, p1, 0x64

    rem-int/lit8 v1, v1, 0x64

    .line 4
    div-int/lit16 p1, p1, 0x2710

    .line 5
    invoke-virtual {p0}, Ljava/util/Calendar;->clear()V

    const/16 v2, 0xb

    .line 6
    invoke-virtual {p0, v2, p2}, Ljava/util/Calendar;->set(II)V

    const/4 p2, 0x5

    .line 7
    invoke-virtual {p0, p2, v0}, Ljava/util/Calendar;->set(II)V

    const/4 p2, 0x1

    sub-int/2addr v1, p2

    const/4 v0, 0x2

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/util/Calendar;->set(II)V

    .line 9
    invoke-virtual {p0, p2, p1}, Ljava/util/Calendar;->set(II)V

    .line 10
    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method public static setTime(Ljava/util/Calendar;IIII)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Ljava/util/Calendar;->set(II)V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0xc

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    .line 9
    .line 10
    .line 11
    const/16 p1, 0xd

    .line 12
    .line 13
    invoke-virtual {p0, p1, p3}, Ljava/util/Calendar;->set(II)V

    .line 14
    .line 15
    .line 16
    const/16 p1, 0xe

    .line 17
    .line 18
    invoke-virtual {p0, p1, p4}, Ljava/util/Calendar;->set(II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
