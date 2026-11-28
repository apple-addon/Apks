.class public final LV0/a0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV0/f0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV0/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final a(JLO1/n;LO1/c;)LV0/U;
    .locals 0

    .line 1
    new-instance p0, LV0/U$b;

    .line 2
    .line 3
    const-wide/16 p3, 0x0

    .line 4
    .line 5
    invoke-static {p3, p4, p1, p2}, LL0/a;->e(JJ)LU0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LV0/U$b;-><init>(LU0/d;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RectangleShape"

    .line 2
    .line 3
    return-object p0
.end method
