.class public final Lׅ/r41;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/x21;


# instance fields
.field public final A:J

.field public final B:Ljava/lang/String;

.field public final synthetic X:Lׅ/s41;

.field public final А:Ljava/lang/String;

.field public final В:Ljava/lang/String;

.field public Х:I

.field public final х:Z


# direct methods
.method public constructor <init>(Lׅ/s41;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/r41;->X:Lׅ/s41;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/r41;->В:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/r41;->B:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/r41;->А:Ljava/lang/String;

    .line 11
    .line 12
    iput-wide p5, p0, Lׅ/r41;->A:J

    .line 13
    .line 14
    iput-boolean p7, p0, Lׅ/r41;->х:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/String;Ljava/lang/String;IZ)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/r41;->X:Lׅ/s41;

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/r41;->B:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v2}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget v6, v0, Lׅ/r41;->Х:I

    .line 18
    .line 19
    const-wide/16 v10, -0x1

    .line 20
    .line 21
    iget-boolean v12, v0, Lׅ/r41;->х:Z

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    iget-object v5, v0, Lׅ/r41;->А:Ljava/lang/String;

    .line 25
    .line 26
    iget-wide v7, v0, Lׅ/r41;->A:J

    .line 27
    .line 28
    const/4 v9, -0x1

    .line 29
    move-object/from16 v2, p1

    .line 30
    .line 31
    invoke-virtual/range {v1 .. v12}, Lׅ/s41;->Н(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJZ)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget v7, v0, Lׅ/r41;->Х:I

    .line 37
    .line 38
    iget-boolean v15, v0, Lׅ/r41;->х:Z

    .line 39
    .line 40
    const/16 v16, 0x0

    .line 41
    .line 42
    iget-object v3, v0, Lׅ/r41;->В:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v6, v0, Lׅ/r41;->А:Ljava/lang/String;

    .line 45
    .line 46
    iget-wide v8, v0, Lׅ/r41;->A:J

    .line 47
    .line 48
    const-wide/16 v11, -0x1

    .line 49
    .line 50
    const-wide/16 v13, -0x1

    .line 51
    .line 52
    move-object/from16 v4, p1

    .line 53
    .line 54
    move-object/from16 v5, p2

    .line 55
    .line 56
    move/from16 v10, p3

    .line 57
    .line 58
    move-object v2, v1

    .line 59
    invoke-virtual/range {v2 .. v16}, Lׅ/s41;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIJJZZ)J

    .line 60
    .line 61
    .line 62
    move-result-wide v1

    .line 63
    :goto_0
    const-wide/16 v3, 0x0

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    cmp-long v6, v1, v3

    .line 67
    .line 68
    if-eqz v6, :cond_1

    .line 69
    .line 70
    iget v1, v0, Lׅ/r41;->Х:I

    .line 71
    .line 72
    add-int/2addr v1, v5

    .line 73
    iput v1, v0, Lׅ/r41;->Х:I

    .line 74
    .line 75
    :cond_1
    return v5
.end method
