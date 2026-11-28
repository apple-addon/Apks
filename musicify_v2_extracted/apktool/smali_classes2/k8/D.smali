.class public final synthetic Lk8/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/l;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Loi/s;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Loi/l;

.field public final synthetic h:Loi/p;

.field public final synthetic j:Loi/q;

.field public final synthetic k:Loi/q;

.field public final synthetic l:Ljava/util/List;

.field public final synthetic x:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/l;Lz0/t0;Loi/l;Loi/s;Loi/l;Loi/l;Loi/l;Loi/p;Loi/q;Loi/q;Ljava/util/List;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/D;->a:Lcom/apple/android/music/concerts/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/D;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/D;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/D;->d:Loi/s;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/D;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/D;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/D;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/D;->h:Loi/p;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/D;->j:Loi/q;

    .line 21
    .line 22
    iput-object p10, p0, Lk8/D;->k:Loi/q;

    .line 23
    .line 24
    iput-object p11, p0, Lk8/D;->l:Ljava/util/List;

    .line 25
    .line 26
    iput-object p12, p0, Lk8/D;->x:Loi/a;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v12, p1

    .line 2
    check-cast v12, Lz0/n;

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
    const/4 v0, 0x1

    .line 12
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v13

    .line 16
    iget-object v10, p0, Lk8/D;->l:Ljava/util/List;

    .line 17
    .line 18
    iget-object v11, p0, Lk8/D;->x:Loi/a;

    .line 19
    .line 20
    iget-object v0, p0, Lk8/D;->a:Lcom/apple/android/music/concerts/l;

    .line 21
    .line 22
    iget-object v1, p0, Lk8/D;->b:Lz0/t0;

    .line 23
    .line 24
    iget-object v2, p0, Lk8/D;->c:Loi/l;

    .line 25
    .line 26
    iget-object v3, p0, Lk8/D;->d:Loi/s;

    .line 27
    .line 28
    iget-object v4, p0, Lk8/D;->e:Loi/l;

    .line 29
    .line 30
    iget-object v5, p0, Lk8/D;->f:Loi/l;

    .line 31
    .line 32
    iget-object v6, p0, Lk8/D;->g:Loi/l;

    .line 33
    .line 34
    iget-object v7, p0, Lk8/D;->h:Loi/p;

    .line 35
    .line 36
    iget-object v8, p0, Lk8/D;->j:Loi/q;

    .line 37
    .line 38
    iget-object v9, p0, Lk8/D;->k:Loi/q;

    .line 39
    .line 40
    invoke-static/range {v0 .. v13}, Lk8/X;->a(Lcom/apple/android/music/concerts/l;Lz0/t0;Loi/l;Loi/s;Loi/l;Loi/l;Loi/l;Loi/p;Loi/q;Loi/q;Ljava/util/List;Loi/a;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
