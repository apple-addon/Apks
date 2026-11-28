.class public final Lxh/y;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:J

.field public final synthetic L:J

.field public final synthetic M:LH0/h;

.field public final synthetic Q:I

.field public final synthetic T:I

.field public final synthetic U:I

.field public final synthetic a:Lxh/P;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/P<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LH0/h;

.field public final synthetic c:LO0/i;

.field public final synthetic d:F

.field public final synthetic e:LV0/f0;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:LH0/h;

.field public final synthetic l:Z

.field public final synthetic x:LH0/h;

.field public final synthetic y:LH0/h;


# direct methods
.method public constructor <init>(Lxh/P;LH0/h;LO0/i;FLV0/f0;JJFFLH0/h;ZLH0/h;LH0/h;JJLH0/h;III)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/y;->a:Lxh/P;

    iput-object p2, p0, Lxh/y;->b:LH0/h;

    iput-object p3, p0, Lxh/y;->c:LO0/i;

    iput p4, p0, Lxh/y;->d:F

    iput-object p5, p0, Lxh/y;->e:LV0/f0;

    iput-wide p6, p0, Lxh/y;->f:J

    iput-wide p8, p0, Lxh/y;->g:J

    iput p10, p0, Lxh/y;->h:F

    iput p11, p0, Lxh/y;->j:F

    iput-object p12, p0, Lxh/y;->k:LH0/h;

    iput-boolean p13, p0, Lxh/y;->l:Z

    iput-object p14, p0, Lxh/y;->x:LH0/h;

    iput-object p15, p0, Lxh/y;->y:LH0/h;

    move-wide/from16 p1, p16

    iput-wide p1, p0, Lxh/y;->H:J

    move-wide/from16 p1, p18

    iput-wide p1, p0, Lxh/y;->L:J

    move-object/from16 p1, p20

    iput-object p1, p0, Lxh/y;->M:LH0/h;

    move/from16 p1, p21

    iput p1, p0, Lxh/y;->Q:I

    move/from16 p1, p22

    iput p1, p0, Lxh/y;->T:I

    move/from16 p1, p23

    iput p1, p0, Lxh/y;->U:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v20, p1

    .line 4
    .line 5
    check-cast v20, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget v1, v0, Lxh/y;->Q:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v21

    .line 22
    iget v1, v0, Lxh/y;->T:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v22

    .line 28
    iget-object v1, v0, Lxh/y;->M:LH0/h;

    .line 29
    .line 30
    move-object/from16 v19, v1

    .line 31
    .line 32
    iget-object v1, v0, Lxh/y;->b:LH0/h;

    .line 33
    .line 34
    iget-object v11, v0, Lxh/y;->k:LH0/h;

    .line 35
    .line 36
    iget-wide v2, v0, Lxh/y;->H:J

    .line 37
    .line 38
    iget v4, v0, Lxh/y;->U:I

    .line 39
    .line 40
    iget-object v5, v0, Lxh/y;->a:Lxh/P;

    .line 41
    .line 42
    move-wide v15, v2

    .line 43
    iget-object v2, v0, Lxh/y;->c:LO0/i;

    .line 44
    .line 45
    iget v3, v0, Lxh/y;->d:F

    .line 46
    .line 47
    move/from16 v23, v4

    .line 48
    .line 49
    iget-object v4, v0, Lxh/y;->e:LV0/f0;

    .line 50
    .line 51
    move-object v7, v5

    .line 52
    iget-wide v5, v0, Lxh/y;->f:J

    .line 53
    .line 54
    move-object v9, v7

    .line 55
    iget-wide v7, v0, Lxh/y;->g:J

    .line 56
    .line 57
    move-object v10, v9

    .line 58
    iget v9, v0, Lxh/y;->h:F

    .line 59
    .line 60
    move-object v12, v10

    .line 61
    iget v10, v0, Lxh/y;->j:F

    .line 62
    .line 63
    move-object v13, v12

    .line 64
    iget-boolean v12, v0, Lxh/y;->l:Z

    .line 65
    .line 66
    move-object v14, v13

    .line 67
    iget-object v13, v0, Lxh/y;->x:LH0/h;

    .line 68
    .line 69
    move-object/from16 v17, v14

    .line 70
    .line 71
    iget-object v14, v0, Lxh/y;->y:LH0/h;

    .line 72
    .line 73
    move-object/from16 v18, v1

    .line 74
    .line 75
    iget-wide v0, v0, Lxh/y;->L:J

    .line 76
    .line 77
    move-wide/from16 v24, v0

    .line 78
    .line 79
    move-object/from16 v0, v17

    .line 80
    .line 81
    move-object/from16 v1, v18

    .line 82
    .line 83
    move-wide/from16 v17, v24

    .line 84
    .line 85
    invoke-static/range {v0 .. v23}, Lxh/N;->a(Lxh/P;LH0/h;LO0/i;FLV0/f0;JJFFLH0/h;ZLH0/h;LH0/h;JJLH0/h;Lz0/n;III)V

    .line 86
    .line 87
    .line 88
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object v0
.end method
