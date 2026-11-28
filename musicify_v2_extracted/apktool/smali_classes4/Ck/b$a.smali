.class public final LCk/b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCk/b$a$a;
    }
.end annotation


# direct methods
.method public static a(LO/D0;LCk/a;Z)LCk/b;
    .locals 2

    .line 1
    const-string v0, "orientation"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "padding"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LCk/b$a$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p0, v0, p0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p0, v0, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-ne p0, v1, :cond_0

    .line 24
    .line 25
    new-instance p0, LCk/b;

    .line 26
    .line 27
    iget v1, p1, LCk/a;->a:F

    .line 28
    .line 29
    iget p1, p1, LCk/a;->b:F

    .line 30
    .line 31
    invoke-direct {p0, v1, p1}, LCk/b;-><init>(FF)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p0, Lai/n;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    new-instance p0, LCk/b;

    .line 42
    .line 43
    iget v1, p1, LCk/a;->c:F

    .line 44
    .line 45
    iget p1, p1, LCk/a;->d:F

    .line 46
    .line 47
    invoke-direct {p0, v1, p1}, LCk/b;-><init>(FF)V

    .line 48
    .line 49
    .line 50
    :goto_0
    if-ne p2, v0, :cond_2

    .line 51
    .line 52
    new-instance p1, LCk/b;

    .line 53
    .line 54
    iget p2, p0, LCk/b;->b:F

    .line 55
    .line 56
    iget p0, p0, LCk/b;->a:F

    .line 57
    .line 58
    invoke-direct {p1, p2, p0}, LCk/b;-><init>(FF)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_2
    if-nez p2, :cond_3

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    new-instance p0, Lai/n;

    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 68
    .line 69
    .line 70
    throw p0
.end method
