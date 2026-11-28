.class public final synthetic Lk8/y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lj8/C;

.field public final synthetic d:Lj8/x;

.field public final synthetic e:Ljava/util/Set;

.field public final synthetic f:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Loi/a;

.field public final synthetic l:Loi/l;


# direct methods
.method public synthetic constructor <init>(Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/y0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/y0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/y0;->c:Lj8/C;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/y0;->d:Lj8/x;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/y0;->e:Ljava/util/Set;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/y0;->f:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/y0;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/y0;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/y0;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lk8/y0;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, Lk8/y0;->l:Loi/l;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v12

    .line 14
    iget-object v9, p0, Lk8/y0;->k:Loi/a;

    .line 15
    .line 16
    iget-object v10, p0, Lk8/y0;->l:Loi/l;

    .line 17
    .line 18
    iget-object v0, p0, Lk8/y0;->a:Loi/l;

    .line 19
    .line 20
    iget-object v1, p0, Lk8/y0;->b:Loi/l;

    .line 21
    .line 22
    iget-object v2, p0, Lk8/y0;->c:Lj8/C;

    .line 23
    .line 24
    iget-object v3, p0, Lk8/y0;->d:Lj8/x;

    .line 25
    .line 26
    iget-object v4, p0, Lk8/y0;->e:Ljava/util/Set;

    .line 27
    .line 28
    iget-object v5, p0, Lk8/y0;->f:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    iget-object v6, p0, Lk8/y0;->g:Lz0/t0;

    .line 31
    .line 32
    iget-object v7, p0, Lk8/y0;->h:Loi/a;

    .line 33
    .line 34
    iget-object v8, p0, Lk8/y0;->j:Loi/a;

    .line 35
    .line 36
    invoke-static/range {v0 .. v12}, Lk8/z0;->a(Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/l;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
