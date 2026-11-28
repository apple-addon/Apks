.class public final synthetic Lw0/s2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Loi/p;

.field public final synthetic L:LH0/h;

.field public final synthetic a:LI/c;

.field public final synthetic b:LNj/G;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/l;

.field public final synthetic e:LO0/i;

.field public final synthetic f:Lw0/n4;

.field public final synthetic g:F

.field public final synthetic h:Z

.field public final synthetic j:LV0/f0;

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic x:F

.field public final synthetic y:Loi/p;


# direct methods
.method public synthetic constructor <init>(LI/c;LNj/G;Loi/a;Loi/l;LO0/i;Lw0/n4;FZLV0/f0;JJFLoi/p;Loi/p;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/s2;->a:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/s2;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/s2;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/s2;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/s2;->e:LO0/i;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/s2;->f:Lw0/n4;

    .line 15
    .line 16
    iput p7, p0, Lw0/s2;->g:F

    .line 17
    .line 18
    iput-boolean p8, p0, Lw0/s2;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Lw0/s2;->j:LV0/f0;

    .line 21
    .line 22
    iput-wide p10, p0, Lw0/s2;->k:J

    .line 23
    .line 24
    iput-wide p12, p0, Lw0/s2;->l:J

    .line 25
    .line 26
    iput p14, p0, Lw0/s2;->x:F

    .line 27
    .line 28
    iput-object p15, p0, Lw0/s2;->y:Loi/p;

    .line 29
    .line 30
    move-object/from16 p1, p16

    .line 31
    .line 32
    iput-object p1, p0, Lw0/s2;->H:Loi/p;

    .line 33
    .line 34
    move-object/from16 p1, p17

    .line 35
    .line 36
    iput-object p1, p0, Lw0/s2;->L:LH0/h;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v17, p1

    .line 4
    .line 5
    check-cast v17, Lz0/n;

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
    const/16 v1, 0x47

    .line 15
    .line 16
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v18

    .line 20
    iget-object v1, v0, Lw0/s2;->L:LH0/h;

    .line 21
    .line 22
    iget-object v2, v0, Lw0/s2;->a:LI/c;

    .line 23
    .line 24
    move-object/from16 v16, v1

    .line 25
    .line 26
    iget-object v1, v0, Lw0/s2;->b:LNj/G;

    .line 27
    .line 28
    move-object v3, v2

    .line 29
    iget-object v2, v0, Lw0/s2;->c:Loi/a;

    .line 30
    .line 31
    move-object v4, v3

    .line 32
    iget-object v3, v0, Lw0/s2;->d:Loi/l;

    .line 33
    .line 34
    move-object v5, v4

    .line 35
    iget-object v4, v0, Lw0/s2;->e:LO0/i;

    .line 36
    .line 37
    move-object v6, v5

    .line 38
    iget-object v5, v0, Lw0/s2;->f:Lw0/n4;

    .line 39
    .line 40
    move-object v7, v6

    .line 41
    iget v6, v0, Lw0/s2;->g:F

    .line 42
    .line 43
    move-object v8, v7

    .line 44
    iget-boolean v7, v0, Lw0/s2;->h:Z

    .line 45
    .line 46
    move-object v9, v8

    .line 47
    iget-object v8, v0, Lw0/s2;->j:LV0/f0;

    .line 48
    .line 49
    move-object v11, v9

    .line 50
    iget-wide v9, v0, Lw0/s2;->k:J

    .line 51
    .line 52
    move-object v13, v11

    .line 53
    iget-wide v11, v0, Lw0/s2;->l:J

    .line 54
    .line 55
    move-object v14, v13

    .line 56
    iget v13, v0, Lw0/s2;->x:F

    .line 57
    .line 58
    move-object v15, v14

    .line 59
    iget-object v14, v0, Lw0/s2;->y:Loi/p;

    .line 60
    .line 61
    iget-object v0, v0, Lw0/s2;->H:Loi/p;

    .line 62
    .line 63
    move-object/from16 v19, v15

    .line 64
    .line 65
    move-object v15, v0

    .line 66
    move-object/from16 v0, v19

    .line 67
    .line 68
    invoke-static/range {v0 .. v18}, Lw0/N2;->b(LI/c;LNj/G;Loi/a;Loi/l;LO0/i;Lw0/n4;FZLV0/f0;JJFLoi/p;Loi/p;LH0/h;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object v0
.end method
