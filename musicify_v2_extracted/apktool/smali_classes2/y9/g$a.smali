.class public final Ly9/g$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly9/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static synthetic a(Ly9/g;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lci/c;Ljk/B;Lgi/i;I)Ljava/lang/Object;
    .locals 14

    .line 1
    move/from16 v0, p8

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x10

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    move-object v7, v1

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const-string v1, "songs"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :goto_1
    const/4 v1, 0x0

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    and-int/lit16 v0, v0, 0x1000

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 23
    .line 24
    move-object v11, v0

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    move-object/from16 v11, p5

    .line 27
    .line 28
    :goto_2
    const-string v8, "suggestedEdits"

    .line 29
    .line 30
    const-string v10, "android"

    .line 31
    .line 32
    move-object v2, p0

    .line 33
    move-object v3, p1

    .line 34
    move-object/from16 v4, p2

    .line 35
    .line 36
    move-object/from16 v5, p3

    .line 37
    .line 38
    move-object/from16 v6, p4

    .line 39
    .line 40
    move-object/from16 v12, p6

    .line 41
    .line 42
    move-object/from16 v13, p7

    .line 43
    .line 44
    invoke-interface/range {v2 .. v13}, Ly9/g;->b(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljk/B;Lgi/c;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
