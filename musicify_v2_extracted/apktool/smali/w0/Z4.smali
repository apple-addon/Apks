.class public final synthetic Lw0/Z4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LV0/f0;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic j:LH0/h;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LH0/h;LH0/h;LV0/f0;JJJJLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Z4;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Z4;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Z4;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/Z4;->d:LV0/f0;

    .line 11
    .line 12
    iput-wide p5, p0, Lw0/Z4;->e:J

    .line 13
    .line 14
    iput-wide p7, p0, Lw0/Z4;->f:J

    .line 15
    .line 16
    iput-wide p9, p0, Lw0/Z4;->g:J

    .line 17
    .line 18
    iput-wide p11, p0, Lw0/Z4;->h:J

    .line 19
    .line 20
    iput-object p13, p0, Lw0/Z4;->j:LH0/h;

    .line 21
    .line 22
    iput p14, p0, Lw0/Z4;->k:I

    .line 23
    .line 24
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
    iget v1, v0, Lw0/Z4;->k:I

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
    iget-object v12, v0, Lw0/Z4;->j:LH0/h;

    .line 23
    .line 24
    iget-object v1, v0, Lw0/Z4;->a:LO0/i;

    .line 25
    .line 26
    move-object v2, v1

    .line 27
    iget-object v1, v0, Lw0/Z4;->b:LH0/h;

    .line 28
    .line 29
    move-object v3, v2

    .line 30
    iget-object v2, v0, Lw0/Z4;->c:LH0/h;

    .line 31
    .line 32
    move-object v4, v3

    .line 33
    iget-object v3, v0, Lw0/Z4;->d:LV0/f0;

    .line 34
    .line 35
    move-object v6, v4

    .line 36
    iget-wide v4, v0, Lw0/Z4;->e:J

    .line 37
    .line 38
    move-object v8, v6

    .line 39
    iget-wide v6, v0, Lw0/Z4;->f:J

    .line 40
    .line 41
    move-object v10, v8

    .line 42
    iget-wide v8, v0, Lw0/Z4;->g:J

    .line 43
    .line 44
    move-object v11, v1

    .line 45
    iget-wide v0, v0, Lw0/Z4;->h:J

    .line 46
    .line 47
    move-wide v15, v0

    .line 48
    move-object v0, v10

    .line 49
    move-object v1, v11

    .line 50
    move-wide v10, v15

    .line 51
    invoke-static/range {v0 .. v14}, Lw0/i5;->b(LO0/i;LH0/h;LH0/h;LV0/f0;JJJJLH0/h;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object v0
.end method
