.class public final synthetic Lq0/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Z

.field public final synthetic d:LV0/f0;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:LQ/k;

.field public final synthetic j:LH0/h;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;ZLV0/f0;JJFLQ/k;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/a1;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/a1;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lq0/a1;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lq0/a1;->d:LV0/f0;

    .line 11
    .line 12
    iput-wide p5, p0, Lq0/a1;->e:J

    .line 13
    .line 14
    iput-wide p7, p0, Lq0/a1;->f:J

    .line 15
    .line 16
    iput p9, p0, Lq0/a1;->g:F

    .line 17
    .line 18
    iput-object p10, p0, Lq0/a1;->h:LQ/k;

    .line 19
    .line 20
    iput-object p11, p0, Lq0/a1;->j:LH0/h;

    .line 21
    .line 22
    iput p12, p0, Lq0/a1;->k:I

    .line 23
    .line 24
    iput p13, p0, Lq0/a1;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lq0/a1;->k:I

    .line 12
    .line 13
    or-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v12

    .line 19
    iget-object v10, p0, Lq0/a1;->j:LH0/h;

    .line 20
    .line 21
    iget v13, p0, Lq0/a1;->l:I

    .line 22
    .line 23
    iget-object v0, p0, Lq0/a1;->a:Loi/a;

    .line 24
    .line 25
    iget-object v1, p0, Lq0/a1;->b:LO0/i;

    .line 26
    .line 27
    iget-boolean v2, p0, Lq0/a1;->c:Z

    .line 28
    .line 29
    iget-object v3, p0, Lq0/a1;->d:LV0/f0;

    .line 30
    .line 31
    iget-wide v4, p0, Lq0/a1;->e:J

    .line 32
    .line 33
    iget-wide v6, p0, Lq0/a1;->f:J

    .line 34
    .line 35
    iget v8, p0, Lq0/a1;->g:F

    .line 36
    .line 37
    iget-object v9, p0, Lq0/a1;->h:LQ/k;

    .line 38
    .line 39
    invoke-static/range {v0 .. v13}, Lq0/c1;->b(Loi/a;LO0/i;ZLV0/f0;JJFLQ/k;LH0/h;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
