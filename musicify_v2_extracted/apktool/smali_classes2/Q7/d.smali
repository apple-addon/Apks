.class public final synthetic LQ7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/v;


# virtual methods
.method public final j(Ljava/lang/String;Ljava/lang/Boolean;LN/d;Ljava/lang/Object;Ljava/lang/Object;Lz0/n;Ljava/lang/Integer;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    move-object v2, p0

    .line 4
    check-cast v2, Ljava/lang/String;

    .line 5
    .line 6
    move-object v4, p2

    .line 7
    check-cast v4, Ljava/lang/String;

    .line 8
    .line 9
    move-object v6, p3

    .line 10
    check-cast v6, Loi/a;

    .line 11
    .line 12
    move-object/from16 v7, p4

    .line 13
    .line 14
    check-cast v7, Loi/a;

    .line 15
    .line 16
    move-object/from16 v8, p5

    .line 17
    .line 18
    check-cast v8, Ljava/lang/String;

    .line 19
    .line 20
    move-object/from16 v9, p6

    .line 21
    .line 22
    check-cast v9, Ljava/lang/String;

    .line 23
    .line 24
    move-object/from16 v10, p7

    .line 25
    .line 26
    check-cast v10, Ljava/lang/String;

    .line 27
    .line 28
    const-string p0, "desc"

    .line 29
    .line 30
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, LQ7/e;

    .line 34
    .line 35
    sget-object v1, LQ7/e$a;->MLI_COMPLETION:LQ7/e$a;

    .line 36
    .line 37
    const/16 v11, 0x24

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    move-object v3, p1

    .line 41
    invoke-direct/range {v0 .. v11}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method
