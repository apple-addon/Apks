.class public final Lqj/I;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqj/I$a;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static a(LYi/j;)LEi/B;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, Lqj/I$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    aget p0, v0, p0

    .line 12
    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    if-eq p0, v0, :cond_4

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p0, v0, :cond_3

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p0, v0, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    if-eq p0, v0, :cond_1

    .line 24
    .line 25
    sget-object p0, LEi/B;->FINAL:LEi/B;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object p0, LEi/B;->SEALED:LEi/B;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_2
    sget-object p0, LEi/B;->ABSTRACT:LEi/B;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_3
    sget-object p0, LEi/B;->OPEN:LEi/B;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_4
    sget-object p0, LEi/B;->FINAL:LEi/B;

    .line 38
    .line 39
    return-object p0
.end method
