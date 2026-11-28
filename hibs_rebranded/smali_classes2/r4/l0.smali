.class public Lr4/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lq4/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lq4/h;->a()Lq4/e;

    move-result-object v0

    invoke-direct {p0, v0}, Lr4/l0;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/l0;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/l0;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/l0;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/l0$e;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/l0$e;-><init>(Lr4/l0;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/l0$f;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/l0$f;-><init>(Lr4/l0;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/l0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/l0$h;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/l0$h;-><init>(Lr4/l0;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/l0$i;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/l0$i;-><init>(Lr4/l0;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    move-object/from16 v7, p9

    .line 16
    .line 17
    move-object/from16 v8, p10

    .line 18
    .line 19
    move-object/from16 v9, p11

    .line 20
    .line 21
    move-object/from16 v10, p12

    .line 22
    .line 23
    move-object/from16 v11, p13

    .line 24
    .line 25
    move-object/from16 v12, p14

    .line 26
    .line 27
    move-object/from16 v13, p15

    .line 28
    .line 29
    move-object/from16 v14, p16

    .line 30
    .line 31
    move-object/from16 v15, p17

    .line 32
    .line 33
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/stream.{Container}"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    iget-object v14, v0, Lr4/l0;->a:Lq4/e;

    .line 52
    .line 53
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v15

    .line 57
    invoke-virtual {v14, v15}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v14

    .line 61
    const-string v15, "\\{Container\\}"

    .line 62
    .line 63
    invoke-virtual {v13, v15, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    new-instance v14, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance v15, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    move-object/from16 v16, v15

    .line 80
    .line 81
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 82
    .line 83
    move-object/from16 p2, v13

    .line 84
    .line 85
    const-string v13, "DeviceProfileId"

    .line 86
    .line 87
    invoke-virtual {v15, v13, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    move-object/from16 p2, v13

    .line 96
    .line 97
    move-object/from16 v16, v15

    .line 98
    .line 99
    :goto_0
    if-eqz v2, :cond_1

    .line 100
    .line 101
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 102
    .line 103
    const-string v13, "DeviceId"

    .line 104
    .line 105
    invoke-virtual {v1, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 110
    .line 111
    .line 112
    :cond_1
    if-eqz v3, :cond_2

    .line 113
    .line 114
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 115
    .line 116
    const-string v2, "AudioCodec"

    .line 117
    .line 118
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 123
    .line 124
    .line 125
    :cond_2
    if-eqz v4, :cond_3

    .line 126
    .line 127
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 128
    .line 129
    const-string v2, "EnableAutoStreamCopy"

    .line 130
    .line 131
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 136
    .line 137
    .line 138
    :cond_3
    if-eqz v5, :cond_4

    .line 139
    .line 140
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 141
    .line 142
    const-string v2, "AudioSampleRate"

    .line 143
    .line 144
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 149
    .line 150
    .line 151
    :cond_4
    if-eqz v6, :cond_5

    .line 152
    .line 153
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 154
    .line 155
    const-string v2, "AudioBitRate"

    .line 156
    .line 157
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    :cond_5
    if-eqz v7, :cond_6

    .line 165
    .line 166
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 167
    .line 168
    const-string v2, "AudioChannels"

    .line 169
    .line 170
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 175
    .line 176
    .line 177
    :cond_6
    if-eqz v8, :cond_7

    .line 178
    .line 179
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 180
    .line 181
    const-string v2, "MaxAudioChannels"

    .line 182
    .line 183
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 188
    .line 189
    .line 190
    :cond_7
    if-eqz v9, :cond_8

    .line 191
    .line 192
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 193
    .line 194
    const-string v2, "Static"

    .line 195
    .line 196
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 201
    .line 202
    .line 203
    :cond_8
    if-eqz v10, :cond_9

    .line 204
    .line 205
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 206
    .line 207
    const-string v2, "Profile"

    .line 208
    .line 209
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 214
    .line 215
    .line 216
    :cond_9
    if-eqz v11, :cond_a

    .line 217
    .line 218
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 219
    .line 220
    const-string v2, "Level"

    .line 221
    .line 222
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 227
    .line 228
    .line 229
    :cond_a
    if-eqz v12, :cond_b

    .line 230
    .line 231
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 232
    .line 233
    const-string v2, "Framerate"

    .line 234
    .line 235
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 240
    .line 241
    .line 242
    :cond_b
    move-object/from16 v1, p15

    .line 243
    .line 244
    if-eqz v1, :cond_c

    .line 245
    .line 246
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 247
    .line 248
    const-string v3, "MaxFramerate"

    .line 249
    .line 250
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 255
    .line 256
    .line 257
    :cond_c
    move-object/from16 v1, p16

    .line 258
    .line 259
    if-eqz v1, :cond_d

    .line 260
    .line 261
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 262
    .line 263
    const-string v3, "CopyTimestamps"

    .line 264
    .line 265
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 270
    .line 271
    .line 272
    :cond_d
    move-object/from16 v1, p17

    .line 273
    .line 274
    if-eqz v1, :cond_e

    .line 275
    .line 276
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 277
    .line 278
    const-string v3, "StartTimeTicks"

    .line 279
    .line 280
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 285
    .line 286
    .line 287
    :cond_e
    move-object/from16 v1, p18

    .line 288
    .line 289
    if-eqz v1, :cond_f

    .line 290
    .line 291
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 292
    .line 293
    const-string v3, "Width"

    .line 294
    .line 295
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 300
    .line 301
    .line 302
    :cond_f
    move-object/from16 v1, p19

    .line 303
    .line 304
    if-eqz v1, :cond_10

    .line 305
    .line 306
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 307
    .line 308
    const-string v3, "Height"

    .line 309
    .line 310
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 315
    .line 316
    .line 317
    :cond_10
    move-object/from16 v1, p20

    .line 318
    .line 319
    if-eqz v1, :cond_11

    .line 320
    .line 321
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 322
    .line 323
    const-string v3, "MaxWidth"

    .line 324
    .line 325
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 330
    .line 331
    .line 332
    :cond_11
    move-object/from16 v1, p21

    .line 333
    .line 334
    if-eqz v1, :cond_12

    .line 335
    .line 336
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 337
    .line 338
    const-string v3, "MaxHeight"

    .line 339
    .line 340
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 345
    .line 346
    .line 347
    :cond_12
    move-object/from16 v1, p22

    .line 348
    .line 349
    if-eqz v1, :cond_13

    .line 350
    .line 351
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 352
    .line 353
    const-string v3, "VideoBitRate"

    .line 354
    .line 355
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 360
    .line 361
    .line 362
    :cond_13
    move-object/from16 v1, p23

    .line 363
    .line 364
    if-eqz v1, :cond_14

    .line 365
    .line 366
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 367
    .line 368
    const-string v3, "SubtitleStreamIndex"

    .line 369
    .line 370
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 375
    .line 376
    .line 377
    :cond_14
    move-object/from16 v1, p24

    .line 378
    .line 379
    if-eqz v1, :cond_15

    .line 380
    .line 381
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 382
    .line 383
    const-string v3, "SubtitleMethod"

    .line 384
    .line 385
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 390
    .line 391
    .line 392
    :cond_15
    move-object/from16 v1, p25

    .line 393
    .line 394
    if-eqz v1, :cond_16

    .line 395
    .line 396
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 397
    .line 398
    const-string v3, "MaxRefFrames"

    .line 399
    .line 400
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 405
    .line 406
    .line 407
    :cond_16
    move-object/from16 v1, p26

    .line 408
    .line 409
    if-eqz v1, :cond_17

    .line 410
    .line 411
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 412
    .line 413
    const-string v3, "MaxVideoBitDepth"

    .line 414
    .line 415
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 420
    .line 421
    .line 422
    :cond_17
    move-object/from16 v1, p27

    .line 423
    .line 424
    if-eqz v1, :cond_18

    .line 425
    .line 426
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 427
    .line 428
    const-string v3, "VideoCodec"

    .line 429
    .line 430
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 435
    .line 436
    .line 437
    :cond_18
    move-object/from16 v1, p28

    .line 438
    .line 439
    if-eqz v1, :cond_19

    .line 440
    .line 441
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 442
    .line 443
    const-string v3, "AudioStreamIndex"

    .line 444
    .line 445
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 450
    .line 451
    .line 452
    :cond_19
    move-object/from16 v1, p29

    .line 453
    .line 454
    if-eqz v1, :cond_1a

    .line 455
    .line 456
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 457
    .line 458
    const-string v3, "VideoStreamIndex"

    .line 459
    .line 460
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 465
    .line 466
    .line 467
    :cond_1a
    new-instance v1, Ljava/util/HashMap;

    .line 468
    .line 469
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 470
    .line 471
    .line 472
    new-instance v2, Ljava/util/HashMap;

    .line 473
    .line 474
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 475
    .line 476
    .line 477
    const/4 v3, 0x0

    .line 478
    new-array v4, v3, [Ljava/lang/String;

    .line 479
    .line 480
    iget-object v5, v0, Lr4/l0;->a:Lq4/e;

    .line 481
    .line 482
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    if-eqz v4, :cond_1b

    .line 487
    .line 488
    const-string v5, "Accept"

    .line 489
    .line 490
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    :cond_1b
    new-array v3, v3, [Ljava/lang/String;

    .line 494
    .line 495
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 496
    .line 497
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    const-string v4, "Content-Type"

    .line 502
    .line 503
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-object/from16 v3, p30

    .line 507
    .line 508
    if-eqz v3, :cond_1c

    .line 509
    .line 510
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 511
    .line 512
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 513
    .line 514
    .line 515
    move-result-object v4

    .line 516
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 517
    .line 518
    .line 519
    move-result-object v4

    .line 520
    new-instance v5, Lr4/l0$g;

    .line 521
    .line 522
    invoke-direct {v5, v0, v3}, Lr4/l0$g;-><init>(Lr4/l0;Lq4/l$b;)V

    .line 523
    .line 524
    .line 525
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    :cond_1c
    const-string v3, "apikeyauth"

    .line 529
    .line 530
    const-string v4, "embyauth"

    .line 531
    .line 532
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 537
    .line 538
    const-string v5, "GET"

    .line 539
    .line 540
    const/4 v6, 0x0

    .line 541
    move-object/from16 p1, v4

    .line 542
    .line 543
    move-object/from16 p3, v5

    .line 544
    .line 545
    move-object/from16 p4, v14

    .line 546
    .line 547
    move-object/from16 p5, v16

    .line 548
    .line 549
    move-object/from16 p6, v6

    .line 550
    .line 551
    move-object/from16 p7, v1

    .line 552
    .line 553
    move-object/from16 p8, v2

    .line 554
    .line 555
    move-object/from16 p9, v3

    .line 556
    .line 557
    move-object/from16 p10, p31

    .line 558
    .line 559
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    return-object v1
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/l0;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling getVideosByIdStreamByContainer(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling getVideosByIdStreamByContainer(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/stream"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/l0;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/l0$d;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/l0$d;-><init>(Lr4/l0;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "GET"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/l0;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling getVideosByIdStream(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling getVideosByIdStream(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/l0;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/l0$k;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/l0$k;-><init>(Lr4/l0;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/l0$l;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/l0$l;-><init>(Lr4/l0;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/l0;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/l0$b;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/l0$b;-><init>(Lr4/l0;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/l0$c;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/l0$c;-><init>(Lr4/l0;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    move-object/from16 v7, p9

    .line 16
    .line 17
    move-object/from16 v8, p10

    .line 18
    .line 19
    move-object/from16 v9, p11

    .line 20
    .line 21
    move-object/from16 v10, p12

    .line 22
    .line 23
    move-object/from16 v11, p13

    .line 24
    .line 25
    move-object/from16 v12, p14

    .line 26
    .line 27
    move-object/from16 v13, p15

    .line 28
    .line 29
    move-object/from16 v14, p16

    .line 30
    .line 31
    move-object/from16 v15, p17

    .line 32
    .line 33
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/stream.{Container}"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    iget-object v14, v0, Lr4/l0;->a:Lq4/e;

    .line 52
    .line 53
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v15

    .line 57
    invoke-virtual {v14, v15}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v14

    .line 61
    const-string v15, "\\{Container\\}"

    .line 62
    .line 63
    invoke-virtual {v13, v15, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    new-instance v14, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance v15, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    move-object/from16 v16, v15

    .line 80
    .line 81
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 82
    .line 83
    move-object/from16 p2, v13

    .line 84
    .line 85
    const-string v13, "DeviceProfileId"

    .line 86
    .line 87
    invoke-virtual {v15, v13, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    move-object/from16 p2, v13

    .line 96
    .line 97
    move-object/from16 v16, v15

    .line 98
    .line 99
    :goto_0
    if-eqz v2, :cond_1

    .line 100
    .line 101
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 102
    .line 103
    const-string v13, "DeviceId"

    .line 104
    .line 105
    invoke-virtual {v1, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 110
    .line 111
    .line 112
    :cond_1
    if-eqz v3, :cond_2

    .line 113
    .line 114
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 115
    .line 116
    const-string v2, "AudioCodec"

    .line 117
    .line 118
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 123
    .line 124
    .line 125
    :cond_2
    if-eqz v4, :cond_3

    .line 126
    .line 127
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 128
    .line 129
    const-string v2, "EnableAutoStreamCopy"

    .line 130
    .line 131
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 136
    .line 137
    .line 138
    :cond_3
    if-eqz v5, :cond_4

    .line 139
    .line 140
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 141
    .line 142
    const-string v2, "AudioSampleRate"

    .line 143
    .line 144
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 149
    .line 150
    .line 151
    :cond_4
    if-eqz v6, :cond_5

    .line 152
    .line 153
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 154
    .line 155
    const-string v2, "AudioBitRate"

    .line 156
    .line 157
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    :cond_5
    if-eqz v7, :cond_6

    .line 165
    .line 166
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 167
    .line 168
    const-string v2, "AudioChannels"

    .line 169
    .line 170
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 175
    .line 176
    .line 177
    :cond_6
    if-eqz v8, :cond_7

    .line 178
    .line 179
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 180
    .line 181
    const-string v2, "MaxAudioChannels"

    .line 182
    .line 183
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 188
    .line 189
    .line 190
    :cond_7
    if-eqz v9, :cond_8

    .line 191
    .line 192
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 193
    .line 194
    const-string v2, "Static"

    .line 195
    .line 196
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 201
    .line 202
    .line 203
    :cond_8
    if-eqz v10, :cond_9

    .line 204
    .line 205
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 206
    .line 207
    const-string v2, "Profile"

    .line 208
    .line 209
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 214
    .line 215
    .line 216
    :cond_9
    if-eqz v11, :cond_a

    .line 217
    .line 218
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 219
    .line 220
    const-string v2, "Level"

    .line 221
    .line 222
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 227
    .line 228
    .line 229
    :cond_a
    if-eqz v12, :cond_b

    .line 230
    .line 231
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 232
    .line 233
    const-string v2, "Framerate"

    .line 234
    .line 235
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 240
    .line 241
    .line 242
    :cond_b
    move-object/from16 v1, p15

    .line 243
    .line 244
    if-eqz v1, :cond_c

    .line 245
    .line 246
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 247
    .line 248
    const-string v3, "MaxFramerate"

    .line 249
    .line 250
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 255
    .line 256
    .line 257
    :cond_c
    move-object/from16 v1, p16

    .line 258
    .line 259
    if-eqz v1, :cond_d

    .line 260
    .line 261
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 262
    .line 263
    const-string v3, "CopyTimestamps"

    .line 264
    .line 265
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 270
    .line 271
    .line 272
    :cond_d
    move-object/from16 v1, p17

    .line 273
    .line 274
    if-eqz v1, :cond_e

    .line 275
    .line 276
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 277
    .line 278
    const-string v3, "StartTimeTicks"

    .line 279
    .line 280
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 285
    .line 286
    .line 287
    :cond_e
    move-object/from16 v1, p18

    .line 288
    .line 289
    if-eqz v1, :cond_f

    .line 290
    .line 291
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 292
    .line 293
    const-string v3, "Width"

    .line 294
    .line 295
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 300
    .line 301
    .line 302
    :cond_f
    move-object/from16 v1, p19

    .line 303
    .line 304
    if-eqz v1, :cond_10

    .line 305
    .line 306
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 307
    .line 308
    const-string v3, "Height"

    .line 309
    .line 310
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 315
    .line 316
    .line 317
    :cond_10
    move-object/from16 v1, p20

    .line 318
    .line 319
    if-eqz v1, :cond_11

    .line 320
    .line 321
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 322
    .line 323
    const-string v3, "MaxWidth"

    .line 324
    .line 325
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 330
    .line 331
    .line 332
    :cond_11
    move-object/from16 v1, p21

    .line 333
    .line 334
    if-eqz v1, :cond_12

    .line 335
    .line 336
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 337
    .line 338
    const-string v3, "MaxHeight"

    .line 339
    .line 340
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 345
    .line 346
    .line 347
    :cond_12
    move-object/from16 v1, p22

    .line 348
    .line 349
    if-eqz v1, :cond_13

    .line 350
    .line 351
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 352
    .line 353
    const-string v3, "VideoBitRate"

    .line 354
    .line 355
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 360
    .line 361
    .line 362
    :cond_13
    move-object/from16 v1, p23

    .line 363
    .line 364
    if-eqz v1, :cond_14

    .line 365
    .line 366
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 367
    .line 368
    const-string v3, "SubtitleStreamIndex"

    .line 369
    .line 370
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 375
    .line 376
    .line 377
    :cond_14
    move-object/from16 v1, p24

    .line 378
    .line 379
    if-eqz v1, :cond_15

    .line 380
    .line 381
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 382
    .line 383
    const-string v3, "SubtitleMethod"

    .line 384
    .line 385
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 390
    .line 391
    .line 392
    :cond_15
    move-object/from16 v1, p25

    .line 393
    .line 394
    if-eqz v1, :cond_16

    .line 395
    .line 396
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 397
    .line 398
    const-string v3, "MaxRefFrames"

    .line 399
    .line 400
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 405
    .line 406
    .line 407
    :cond_16
    move-object/from16 v1, p26

    .line 408
    .line 409
    if-eqz v1, :cond_17

    .line 410
    .line 411
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 412
    .line 413
    const-string v3, "MaxVideoBitDepth"

    .line 414
    .line 415
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 420
    .line 421
    .line 422
    :cond_17
    move-object/from16 v1, p27

    .line 423
    .line 424
    if-eqz v1, :cond_18

    .line 425
    .line 426
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 427
    .line 428
    const-string v3, "VideoCodec"

    .line 429
    .line 430
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 435
    .line 436
    .line 437
    :cond_18
    move-object/from16 v1, p28

    .line 438
    .line 439
    if-eqz v1, :cond_19

    .line 440
    .line 441
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 442
    .line 443
    const-string v3, "AudioStreamIndex"

    .line 444
    .line 445
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 450
    .line 451
    .line 452
    :cond_19
    move-object/from16 v1, p29

    .line 453
    .line 454
    if-eqz v1, :cond_1a

    .line 455
    .line 456
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 457
    .line 458
    const-string v3, "VideoStreamIndex"

    .line 459
    .line 460
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 465
    .line 466
    .line 467
    :cond_1a
    new-instance v1, Ljava/util/HashMap;

    .line 468
    .line 469
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 470
    .line 471
    .line 472
    new-instance v2, Ljava/util/HashMap;

    .line 473
    .line 474
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 475
    .line 476
    .line 477
    const/4 v3, 0x0

    .line 478
    new-array v4, v3, [Ljava/lang/String;

    .line 479
    .line 480
    iget-object v5, v0, Lr4/l0;->a:Lq4/e;

    .line 481
    .line 482
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    if-eqz v4, :cond_1b

    .line 487
    .line 488
    const-string v5, "Accept"

    .line 489
    .line 490
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    :cond_1b
    new-array v3, v3, [Ljava/lang/String;

    .line 494
    .line 495
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 496
    .line 497
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    const-string v4, "Content-Type"

    .line 502
    .line 503
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-object/from16 v3, p30

    .line 507
    .line 508
    if-eqz v3, :cond_1c

    .line 509
    .line 510
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 511
    .line 512
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 513
    .line 514
    .line 515
    move-result-object v4

    .line 516
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 517
    .line 518
    .line 519
    move-result-object v4

    .line 520
    new-instance v5, Lr4/l0$a;

    .line 521
    .line 522
    invoke-direct {v5, v0, v3}, Lr4/l0$a;-><init>(Lr4/l0;Lq4/l$b;)V

    .line 523
    .line 524
    .line 525
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    :cond_1c
    const-string v3, "apikeyauth"

    .line 529
    .line 530
    const-string v4, "embyauth"

    .line 531
    .line 532
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 537
    .line 538
    const-string v5, "HEAD"

    .line 539
    .line 540
    const/4 v6, 0x0

    .line 541
    move-object/from16 p1, v4

    .line 542
    .line 543
    move-object/from16 p3, v5

    .line 544
    .line 545
    move-object/from16 p4, v14

    .line 546
    .line 547
    move-object/from16 p5, v16

    .line 548
    .line 549
    move-object/from16 p6, v6

    .line 550
    .line 551
    move-object/from16 p7, v1

    .line 552
    .line 553
    move-object/from16 p8, v2

    .line 554
    .line 555
    move-object/from16 p9, v3

    .line 556
    .line 557
    move-object/from16 p10, p31

    .line 558
    .line 559
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    return-object v1
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/l0;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling headVideosByIdStreamByContainer(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling headVideosByIdStreamByContainer(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/stream"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/l0;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/l0;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/l0;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/l0;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/l0$j;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/l0$j;-><init>(Lr4/l0;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/l0;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "HEAD"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public final t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/l0;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling headVideosByIdStream(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling headVideosByIdStream(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/l0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/l0;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public v(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/l0;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method
