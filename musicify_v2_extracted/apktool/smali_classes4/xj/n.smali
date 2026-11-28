.class public final Lxj/n;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxj/n$a;
    }
.end annotation


# direct methods
.method public static final a(Luj/p0;)Lxj/q;
    .locals 1

    .line 1
    sget-object v0, Lxj/n$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    sget-object p0, Lxj/q;->OUT:Lxj/q;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p0, Lai/n;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    sget-object p0, Lxj/q;->IN:Lxj/q;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    sget-object p0, Lxj/q;->INV:Lxj/q;

    .line 31
    .line 32
    return-object p0
.end method
