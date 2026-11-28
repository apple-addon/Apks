.class public final synthetic Lk8/L1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Loi/a;

.field public final synthetic L:Loi/a;

.field public final synthetic M:Loi/l;

.field public final synthetic Q:Lj8/C;

.field public final synthetic T:Loi/l;

.field public final synthetic U:Ljava/util/List;

.field public final synthetic a:Lcom/apple/android/music/concerts/y;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lj8/C;

.field public final synthetic e:Lj8/x;

.field public final synthetic f:Ljava/util/Set;

.field public final synthetic g:Loi/p;

.field public final synthetic h:Loi/q;

.field public final synthetic j:Loi/q;

.field public final synthetic k:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic l:Lz0/t0;

.field public final synthetic x:Loi/a;

.field public final synthetic y:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/y;Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;Loi/p;Loi/q;Loi/q;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Lj8/C;Loi/l;Ljava/util/List;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk8/L1;->a:Lcom/apple/android/music/concerts/y;

    iput-object p2, p0, Lk8/L1;->b:Loi/l;

    iput-object p3, p0, Lk8/L1;->c:Loi/l;

    iput-object p4, p0, Lk8/L1;->d:Lj8/C;

    iput-object p5, p0, Lk8/L1;->e:Lj8/x;

    iput-object p6, p0, Lk8/L1;->f:Ljava/util/Set;

    iput-object p7, p0, Lk8/L1;->g:Loi/p;

    iput-object p8, p0, Lk8/L1;->h:Loi/q;

    iput-object p9, p0, Lk8/L1;->j:Loi/q;

    iput-object p10, p0, Lk8/L1;->k:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p11, p0, Lk8/L1;->l:Lz0/t0;

    iput-object p12, p0, Lk8/L1;->x:Loi/a;

    iput-object p13, p0, Lk8/L1;->y:Loi/a;

    iput-object p14, p0, Lk8/L1;->H:Loi/a;

    iput-object p15, p0, Lk8/L1;->L:Loi/a;

    move-object/from16 p1, p16

    iput-object p1, p0, Lk8/L1;->M:Loi/l;

    move-object/from16 p1, p17

    iput-object p1, p0, Lk8/L1;->Q:Lj8/C;

    move-object/from16 p1, p18

    iput-object p1, p0, Lk8/L1;->T:Loi/l;

    move-object/from16 p1, p19

    iput-object p1, p0, Lk8/L1;->U:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v19, p1

    .line 4
    .line 5
    check-cast v19, Lz0/n;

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
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v20

    .line 19
    iget-object v1, v0, Lk8/L1;->T:Loi/l;

    .line 20
    .line 21
    iget-object v2, v0, Lk8/L1;->U:Ljava/util/List;

    .line 22
    .line 23
    iget-object v3, v0, Lk8/L1;->a:Lcom/apple/android/music/concerts/y;

    .line 24
    .line 25
    move-object/from16 v17, v1

    .line 26
    .line 27
    iget-object v1, v0, Lk8/L1;->b:Loi/l;

    .line 28
    .line 29
    move-object/from16 v18, v2

    .line 30
    .line 31
    iget-object v2, v0, Lk8/L1;->c:Loi/l;

    .line 32
    .line 33
    move-object v4, v3

    .line 34
    iget-object v3, v0, Lk8/L1;->d:Lj8/C;

    .line 35
    .line 36
    move-object v5, v4

    .line 37
    iget-object v4, v0, Lk8/L1;->e:Lj8/x;

    .line 38
    .line 39
    move-object v6, v5

    .line 40
    iget-object v5, v0, Lk8/L1;->f:Ljava/util/Set;

    .line 41
    .line 42
    move-object v7, v6

    .line 43
    iget-object v6, v0, Lk8/L1;->g:Loi/p;

    .line 44
    .line 45
    move-object v8, v7

    .line 46
    iget-object v7, v0, Lk8/L1;->h:Loi/q;

    .line 47
    .line 48
    move-object v9, v8

    .line 49
    iget-object v8, v0, Lk8/L1;->j:Loi/q;

    .line 50
    .line 51
    move-object v10, v9

    .line 52
    iget-object v9, v0, Lk8/L1;->k:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    move-object v11, v10

    .line 55
    iget-object v10, v0, Lk8/L1;->l:Lz0/t0;

    .line 56
    .line 57
    move-object v12, v11

    .line 58
    iget-object v11, v0, Lk8/L1;->x:Loi/a;

    .line 59
    .line 60
    move-object v13, v12

    .line 61
    iget-object v12, v0, Lk8/L1;->y:Loi/a;

    .line 62
    .line 63
    move-object v14, v13

    .line 64
    iget-object v13, v0, Lk8/L1;->H:Loi/a;

    .line 65
    .line 66
    move-object v15, v14

    .line 67
    iget-object v14, v0, Lk8/L1;->L:Loi/a;

    .line 68
    .line 69
    move-object/from16 v16, v15

    .line 70
    .line 71
    iget-object v15, v0, Lk8/L1;->M:Loi/l;

    .line 72
    .line 73
    iget-object v0, v0, Lk8/L1;->Q:Lj8/C;

    .line 74
    .line 75
    move-object/from16 v21, v16

    .line 76
    .line 77
    move-object/from16 v16, v0

    .line 78
    .line 79
    move-object/from16 v0, v21

    .line 80
    .line 81
    invoke-static/range {v0 .. v20}, Lk8/S1;->a(Lcom/apple/android/music/concerts/y;Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;Loi/p;Loi/q;Loi/q;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Lj8/C;Loi/l;Ljava/util/List;Lz0/n;I)V

    .line 82
    .line 83
    .line 84
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object v0
.end method
