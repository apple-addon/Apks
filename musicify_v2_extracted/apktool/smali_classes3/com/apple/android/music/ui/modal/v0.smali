.class public final synthetic Lcom/apple/android/music/ui/modal/v0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LS/T0;

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:Lw0/n4;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/l;

.field public final synthetic k:Loi/l;

.field public final synthetic l:LH0/h;

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/v0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/v0;->b:LS/T0;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/ui/modal/v0;->c:F

    .line 9
    .line 10
    iput-wide p4, p0, Lcom/apple/android/music/ui/modal/v0;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lcom/apple/android/music/ui/modal/v0;->e:J

    .line 13
    .line 14
    iput p8, p0, Lcom/apple/android/music/ui/modal/v0;->f:F

    .line 15
    .line 16
    iput-object p9, p0, Lcom/apple/android/music/ui/modal/v0;->g:Lw0/n4;

    .line 17
    .line 18
    iput-object p10, p0, Lcom/apple/android/music/ui/modal/v0;->h:Loi/a;

    .line 19
    .line 20
    iput-object p11, p0, Lcom/apple/android/music/ui/modal/v0;->j:Loi/l;

    .line 21
    .line 22
    iput-object p12, p0, Lcom/apple/android/music/ui/modal/v0;->k:Loi/l;

    .line 23
    .line 24
    iput-object p13, p0, Lcom/apple/android/music/ui/modal/v0;->l:LH0/h;

    .line 25
    .line 26
    iput p14, p0, Lcom/apple/android/music/ui/modal/v0;->x:I

    .line 27
    .line 28
    iput p15, p0, Lcom/apple/android/music/ui/modal/v0;->y:I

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
    iget v1, v0, Lcom/apple/android/music/ui/modal/v0;->x:I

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
    iget-object v1, v0, Lcom/apple/android/music/ui/modal/v0;->b:LS/T0;

    .line 23
    .line 24
    iget-object v12, v0, Lcom/apple/android/music/ui/modal/v0;->l:LH0/h;

    .line 25
    .line 26
    iget v15, v0, Lcom/apple/android/music/ui/modal/v0;->y:I

    .line 27
    .line 28
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/v0;->a:LO0/i;

    .line 29
    .line 30
    move-object v3, v2

    .line 31
    iget v2, v0, Lcom/apple/android/music/ui/modal/v0;->c:F

    .line 32
    .line 33
    move-object v5, v3

    .line 34
    iget-wide v3, v0, Lcom/apple/android/music/ui/modal/v0;->d:J

    .line 35
    .line 36
    move-object v7, v5

    .line 37
    iget-wide v5, v0, Lcom/apple/android/music/ui/modal/v0;->e:J

    .line 38
    .line 39
    move-object v8, v7

    .line 40
    iget v7, v0, Lcom/apple/android/music/ui/modal/v0;->f:F

    .line 41
    .line 42
    move-object v9, v8

    .line 43
    iget-object v8, v0, Lcom/apple/android/music/ui/modal/v0;->g:Lw0/n4;

    .line 44
    .line 45
    move-object v10, v9

    .line 46
    iget-object v9, v0, Lcom/apple/android/music/ui/modal/v0;->h:Loi/a;

    .line 47
    .line 48
    move-object v11, v10

    .line 49
    iget-object v10, v0, Lcom/apple/android/music/ui/modal/v0;->j:Loi/l;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/apple/android/music/ui/modal/v0;->k:Loi/l;

    .line 52
    .line 53
    move-object/from16 v16, v11

    .line 54
    .line 55
    move-object v11, v0

    .line 56
    move-object/from16 v0, v16

    .line 57
    .line 58
    invoke-static/range {v0 .. v15}, Lcom/apple/android/music/ui/modal/x0;->a(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;Lz0/n;II)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object v0
.end method
