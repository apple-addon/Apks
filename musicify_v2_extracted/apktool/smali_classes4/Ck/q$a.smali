.class public final LCk/q$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCk/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static synthetic a(LCk/q;LO0/i;ZLoi/l;Loi/a;I)LO0/i;
    .locals 7

    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p5, 0x4

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    new-instance p3, LCk/o;

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-direct {p3, p2}, LCk/o;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    move-object v4, p3

    .line 18
    and-int/lit8 p2, p5, 0x8

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    new-instance p4, LCk/p;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p4, p2}, LCk/p;-><init>(I)V

    .line 26
    .line 27
    .line 28
    :cond_2
    move-object v5, p4

    .line 29
    sget-object v6, LCk/c$b;->a:LCk/c$b;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    move-object v0, p0

    .line 33
    move-object v1, p1

    .line 34
    invoke-interface/range {v0 .. v6}, LCk/q;->a(LO0/i;ZLQ/k;Loi/l;Loi/a;LCk/c;)LO0/i;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method
