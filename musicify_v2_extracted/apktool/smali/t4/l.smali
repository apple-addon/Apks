.class public final Lt4/l;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:Lz3/r;

.field public final h:I

.field public final i:[J

.field public final j:[J

.field public final k:I

.field public final l:[Lt4/m;


# direct methods
.method public constructor <init>(IIJJJJLz3/r;I[Lt4/m;I[J[J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lt4/l;->a:I

    .line 5
    .line 6
    iput p2, p0, Lt4/l;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, Lt4/l;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lt4/l;->d:J

    .line 11
    .line 12
    iput-wide p7, p0, Lt4/l;->e:J

    .line 13
    .line 14
    iput-wide p9, p0, Lt4/l;->f:J

    .line 15
    .line 16
    iput-object p11, p0, Lt4/l;->g:Lz3/r;

    .line 17
    .line 18
    iput p12, p0, Lt4/l;->h:I

    .line 19
    .line 20
    iput-object p13, p0, Lt4/l;->l:[Lt4/m;

    .line 21
    .line 22
    iput p14, p0, Lt4/l;->k:I

    .line 23
    .line 24
    iput-object p15, p0, Lt4/l;->i:[J

    .line 25
    .line 26
    move-object/from16 p1, p16

    .line 27
    .line 28
    iput-object p1, p0, Lt4/l;->j:[J

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(Lz3/r;)Lt4/l;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lt4/l;

    .line 4
    .line 5
    iget-object v13, v0, Lt4/l;->l:[Lt4/m;

    .line 6
    .line 7
    iget v14, v0, Lt4/l;->k:I

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    iget v1, v0, Lt4/l;->a:I

    .line 11
    .line 12
    move-object v3, v2

    .line 13
    iget v2, v0, Lt4/l;->b:I

    .line 14
    .line 15
    move-object v5, v3

    .line 16
    iget-wide v3, v0, Lt4/l;->c:J

    .line 17
    .line 18
    move-object v7, v5

    .line 19
    iget-wide v5, v0, Lt4/l;->d:J

    .line 20
    .line 21
    move-object v9, v7

    .line 22
    iget-wide v7, v0, Lt4/l;->e:J

    .line 23
    .line 24
    move-object v11, v9

    .line 25
    iget-wide v9, v0, Lt4/l;->f:J

    .line 26
    .line 27
    iget v12, v0, Lt4/l;->h:I

    .line 28
    .line 29
    iget-object v15, v0, Lt4/l;->i:[J

    .line 30
    .line 31
    iget-object v0, v0, Lt4/l;->j:[J

    .line 32
    .line 33
    move-object/from16 v16, v0

    .line 34
    .line 35
    move-object v0, v11

    .line 36
    move-object/from16 v11, p1

    .line 37
    .line 38
    invoke-direct/range {v0 .. v16}, Lt4/l;-><init>(IIJJJJLz3/r;I[Lt4/m;I[J[J)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method
