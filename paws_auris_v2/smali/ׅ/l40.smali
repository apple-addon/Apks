.class public final Lׅ/l40;
.super Lׅ/m40;
.source "_"


# instance fields
.field public final C:Z

.field public final o:Z

.field public final о:Z


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZ)V
    .locals 8

    .line 1
    const/4 v6, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    move/from16 v7, p9

    .line 9
    .line 10
    invoke-direct/range {v0 .. v7}, Lׅ/m40;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZ)V

    .line 11
    .line 12
    .line 13
    iput-boolean p6, p0, Lׅ/l40;->o:Z

    .line 14
    .line 15
    iput-boolean p7, p0, Lׅ/l40;->о:Z

    .line 16
    .line 17
    move/from16 p1, p8

    .line 18
    .line 19
    iput-boolean p1, p0, Lׅ/l40;->C:Z

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/l40;->о:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method
