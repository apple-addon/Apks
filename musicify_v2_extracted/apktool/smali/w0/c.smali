.class public final synthetic Lw0/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:Loi/p;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LV0/f0;

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:J

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:J


# direct methods
.method public synthetic constructor <init>(LH0/h;LO0/i$a;Loi/p;LH0/h;LV0/f0;JFJJJJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/c;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/c;->b:LO0/i$a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/c;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/c;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/c;->e:LV0/f0;

    .line 13
    .line 14
    iput-wide p6, p0, Lw0/c;->f:J

    .line 15
    .line 16
    iput p8, p0, Lw0/c;->g:F

    .line 17
    .line 18
    iput-wide p9, p0, Lw0/c;->h:J

    .line 19
    .line 20
    iput-wide p11, p0, Lw0/c;->j:J

    .line 21
    .line 22
    iput-wide p13, p0, Lw0/c;->k:J

    .line 23
    .line 24
    move-wide p1, p15

    .line 25
    iput-wide p1, p0, Lw0/c;->l:J

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v16, p1

    .line 4
    .line 5
    check-cast v16, Lz0/n;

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
    const/4 v1, 0x7

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v17

    .line 19
    iget-object v1, v0, Lw0/c;->a:LH0/h;

    .line 20
    .line 21
    iget-wide v12, v0, Lw0/c;->k:J

    .line 22
    .line 23
    iget-wide v14, v0, Lw0/c;->l:J

    .line 24
    .line 25
    move-object v2, v1

    .line 26
    iget-object v1, v0, Lw0/c;->b:LO0/i$a;

    .line 27
    .line 28
    move-object v3, v2

    .line 29
    iget-object v2, v0, Lw0/c;->c:Loi/p;

    .line 30
    .line 31
    move-object v4, v3

    .line 32
    iget-object v3, v0, Lw0/c;->d:LH0/h;

    .line 33
    .line 34
    move-object v5, v4

    .line 35
    iget-object v4, v0, Lw0/c;->e:LV0/f0;

    .line 36
    .line 37
    move-object v7, v5

    .line 38
    iget-wide v5, v0, Lw0/c;->f:J

    .line 39
    .line 40
    move-object v8, v7

    .line 41
    iget v7, v0, Lw0/c;->g:F

    .line 42
    .line 43
    move-object v10, v8

    .line 44
    iget-wide v8, v0, Lw0/c;->h:J

    .line 45
    .line 46
    move-object v11, v1

    .line 47
    iget-wide v0, v0, Lw0/c;->j:J

    .line 48
    .line 49
    move-wide/from16 v18, v0

    .line 50
    .line 51
    move-object v0, v10

    .line 52
    move-object v1, v11

    .line 53
    move-wide/from16 v10, v18

    .line 54
    .line 55
    invoke-static/range {v0 .. v17}, Lw0/l;->a(LH0/h;LO0/i$a;Loi/p;LH0/h;LV0/f0;JFJJJJLz0/n;I)V

    .line 56
    .line 57
    .line 58
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object v0
.end method
