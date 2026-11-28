.class public final synthetic Lw0/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Loi/a;

.field public final synthetic c:LO0/i;

.field public final synthetic d:J

.field public final synthetic e:LK/p1;

.field public final synthetic f:LS1/T;

.field public final synthetic g:LV0/f0;

.field public final synthetic h:J

.field public final synthetic j:F

.field public final synthetic k:F

.field public final synthetic l:LH0/h;

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(ZLoi/a;LO0/i;JLK/p1;LS1/T;LV0/f0;JFFLH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/o;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/o;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/o;->c:LO0/i;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/o;->d:J

    .line 11
    .line 12
    iput-object p6, p0, Lw0/o;->e:LK/p1;

    .line 13
    .line 14
    iput-object p7, p0, Lw0/o;->f:LS1/T;

    .line 15
    .line 16
    iput-object p8, p0, Lw0/o;->g:LV0/f0;

    .line 17
    .line 18
    iput-wide p9, p0, Lw0/o;->h:J

    .line 19
    .line 20
    iput p11, p0, Lw0/o;->j:F

    .line 21
    .line 22
    iput p12, p0, Lw0/o;->k:F

    .line 23
    .line 24
    iput-object p13, p0, Lw0/o;->l:LH0/h;

    .line 25
    .line 26
    iput p14, p0, Lw0/o;->x:I

    .line 27
    .line 28
    iput p15, p0, Lw0/o;->y:I

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v1, v0, Lw0/o;->x:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v14

    .line 22
    iget-object v12, v0, Lw0/o;->l:LH0/h;

    .line 23
    .line 24
    iget v15, v0, Lw0/o;->y:I

    .line 25
    .line 26
    iget-boolean v1, v0, Lw0/o;->a:Z

    .line 27
    .line 28
    move v2, v1

    .line 29
    iget-object v1, v0, Lw0/o;->b:Loi/a;

    .line 30
    .line 31
    move v3, v2

    .line 32
    iget-object v2, v0, Lw0/o;->c:LO0/i;

    .line 33
    .line 34
    move v5, v3

    .line 35
    iget-wide v3, v0, Lw0/o;->d:J

    .line 36
    .line 37
    move v6, v5

    .line 38
    iget-object v5, v0, Lw0/o;->e:LK/p1;

    .line 39
    .line 40
    move v7, v6

    .line 41
    iget-object v6, v0, Lw0/o;->f:LS1/T;

    .line 42
    .line 43
    move v8, v7

    .line 44
    iget-object v7, v0, Lw0/o;->g:LV0/f0;

    .line 45
    .line 46
    move v10, v8

    .line 47
    iget-wide v8, v0, Lw0/o;->h:J

    .line 48
    .line 49
    move v11, v10

    .line 50
    iget v10, v0, Lw0/o;->j:F

    .line 51
    .line 52
    iget v0, v0, Lw0/o;->k:F

    .line 53
    .line 54
    move/from16 v16, v11

    .line 55
    .line 56
    move v11, v0

    .line 57
    move/from16 v0, v16

    .line 58
    .line 59
    invoke-static/range {v0 .. v15}, Lw0/r;->a(ZLoi/a;LO0/i;JLK/p1;LS1/T;LV0/f0;JFFLH0/h;Lz0/n;II)V

    .line 60
    .line 61
    .line 62
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object v0
.end method
