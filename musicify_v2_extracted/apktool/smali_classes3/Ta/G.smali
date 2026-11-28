.class public final LTa/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)LI/Z;
    .locals 9

    .line 1
    new-instance v0, LTa/F;

    .line 2
    .line 3
    move v2, p0

    .line 4
    move v3, p1

    .line 5
    move v4, p2

    .line 6
    move v1, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    move-object/from16 v8, p7

    .line 11
    .line 12
    invoke-direct/range {v0 .. v8}, LTa/F;-><init>(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LI/m;->c(Loi/l;)LI/Z;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
