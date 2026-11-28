.class public final synthetic Lwa/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Loi/a;

.field public final synthetic L:Loi/l;

.field public final synthetic a:Lcom/apple/android/music/replayinapp/s;

.field public final synthetic b:Lcom/apple/android/music/replayinapp/r;

.field public final synthetic c:Lcom/apple/android/music/replayinapp/b;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:Lwa/B0;

.field public final synthetic f:Lwa/E0;

.field public final synthetic g:Loi/l;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Loi/l;

.field public final synthetic k:Loi/q;

.field public final synthetic l:Loi/q;

.field public final synthetic x:Loi/p;

.field public final synthetic y:Loi/p;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/replayinapp/s;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lwa/B0;Lwa/E0;Loi/l;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Loi/a;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/V;->a:Lcom/apple/android/music/replayinapp/s;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/V;->b:Lcom/apple/android/music/replayinapp/r;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/V;->c:Lcom/apple/android/music/replayinapp/b;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/V;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/V;->e:Lwa/B0;

    .line 13
    .line 14
    iput-object p6, p0, Lwa/V;->f:Lwa/E0;

    .line 15
    .line 16
    iput-object p7, p0, Lwa/V;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lwa/V;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lwa/V;->j:Loi/l;

    .line 21
    .line 22
    iput-object p10, p0, Lwa/V;->k:Loi/q;

    .line 23
    .line 24
    iput-object p11, p0, Lwa/V;->l:Loi/q;

    .line 25
    .line 26
    iput-object p12, p0, Lwa/V;->x:Loi/p;

    .line 27
    .line 28
    iput-object p13, p0, Lwa/V;->y:Loi/p;

    .line 29
    .line 30
    iput-object p14, p0, Lwa/V;->H:Loi/a;

    .line 31
    .line 32
    iput-object p15, p0, Lwa/V;->L:Loi/l;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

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
    move-result v16

    .line 19
    iget-object v13, v0, Lwa/V;->H:Loi/a;

    .line 20
    .line 21
    iget-object v14, v0, Lwa/V;->L:Loi/l;

    .line 22
    .line 23
    iget-object v1, v0, Lwa/V;->a:Lcom/apple/android/music/replayinapp/s;

    .line 24
    .line 25
    move-object v2, v1

    .line 26
    iget-object v1, v0, Lwa/V;->b:Lcom/apple/android/music/replayinapp/r;

    .line 27
    .line 28
    move-object v3, v2

    .line 29
    iget-object v2, v0, Lwa/V;->c:Lcom/apple/android/music/replayinapp/b;

    .line 30
    .line 31
    move-object v4, v3

    .line 32
    iget-object v3, v0, Lwa/V;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    move-object v5, v4

    .line 35
    iget-object v4, v0, Lwa/V;->e:Lwa/B0;

    .line 36
    .line 37
    move-object v6, v5

    .line 38
    iget-object v5, v0, Lwa/V;->f:Lwa/E0;

    .line 39
    .line 40
    move-object v7, v6

    .line 41
    iget-object v6, v0, Lwa/V;->g:Loi/l;

    .line 42
    .line 43
    move-object v8, v7

    .line 44
    iget-object v7, v0, Lwa/V;->h:Loi/l;

    .line 45
    .line 46
    move-object v9, v8

    .line 47
    iget-object v8, v0, Lwa/V;->j:Loi/l;

    .line 48
    .line 49
    move-object v10, v9

    .line 50
    iget-object v9, v0, Lwa/V;->k:Loi/q;

    .line 51
    .line 52
    move-object v11, v10

    .line 53
    iget-object v10, v0, Lwa/V;->l:Loi/q;

    .line 54
    .line 55
    move-object v12, v11

    .line 56
    iget-object v11, v0, Lwa/V;->x:Loi/p;

    .line 57
    .line 58
    iget-object v0, v0, Lwa/V;->y:Loi/p;

    .line 59
    .line 60
    move-object/from16 v17, v12

    .line 61
    .line 62
    move-object v12, v0

    .line 63
    move-object/from16 v0, v17

    .line 64
    .line 65
    invoke-static/range {v0 .. v16}, Lcom/apple/android/music/replayinapp/o;->a(Lcom/apple/android/music/replayinapp/s;Lcom/apple/android/music/replayinapp/r;Lcom/apple/android/music/replayinapp/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lwa/B0;Lwa/E0;Loi/l;Loi/l;Loi/l;Loi/q;Loi/q;Loi/p;Loi/p;Loi/a;Loi/l;Lz0/n;I)V

    .line 66
    .line 67
    .line 68
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object v0
.end method
