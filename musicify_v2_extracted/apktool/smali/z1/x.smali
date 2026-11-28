.class public final Lz1/x;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Ljava/lang/String;Lz1/X;JLO1/c;LD1/f$a;II)Lz1/b;
    .locals 7

    .line 1
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    new-instance p0, Lz1/b;

    .line 5
    .line 6
    new-instance v0, LH1/d;

    .line 7
    .line 8
    move-object v4, v3

    .line 9
    move-object v2, p1

    .line 10
    move-object v6, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-direct/range {v0 .. v6}, LH1/d;-><init>(Ljava/lang/String;Lz1/X;Ljava/util/List;Ljava/util/List;LD1/f$a;LO1/c;)V

    .line 13
    .line 14
    .line 15
    move-wide p4, p2

    .line 16
    move-object p1, v0

    .line 17
    const/4 p3, 0x1

    .line 18
    move p2, p6

    .line 19
    invoke-direct/range {p0 .. p5}, Lz1/b;-><init>(LH1/d;IIJ)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
