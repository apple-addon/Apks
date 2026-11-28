.class public final synthetic Lla/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lla/m2;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lz0/D1;

.field public final synthetic e:LI/c;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic j:Z

.field public final synthetic k:Lmh/w;

.field public final synthetic l:Lz0/D1;

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;Lz0/D1;LI/c;ZZZZLmh/w;Lz0/D1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/g;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lla/g;->b:Lla/m2;

    .line 7
    .line 8
    iput-object p3, p0, Lla/g;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lla/g;->d:Lz0/D1;

    .line 11
    .line 12
    iput-object p5, p0, Lla/g;->e:LI/c;

    .line 13
    .line 14
    iput-boolean p6, p0, Lla/g;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lla/g;->g:Z

    .line 17
    .line 18
    iput-boolean p8, p0, Lla/g;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lla/g;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lla/g;->k:Lmh/w;

    .line 23
    .line 24
    iput-object p11, p0, Lla/g;->l:Lz0/D1;

    .line 25
    .line 26
    iput p12, p0, Lla/g;->x:I

    .line 27
    .line 28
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
    iget p1, p0, Lla/g;->x:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v12

    .line 17
    iget-object v1, p0, Lla/g;->b:Lla/m2;

    .line 18
    .line 19
    iget-object v3, p0, Lla/g;->d:Lz0/D1;

    .line 20
    .line 21
    iget-object v4, p0, Lla/g;->e:LI/c;

    .line 22
    .line 23
    iget-object v9, p0, Lla/g;->k:Lmh/w;

    .line 24
    .line 25
    iget-object v10, p0, Lla/g;->l:Lz0/D1;

    .line 26
    .line 27
    iget-object v0, p0, Lla/g;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    iget-object v2, p0, Lla/g;->c:Ljava/lang/String;

    .line 30
    .line 31
    iget-boolean v5, p0, Lla/g;->f:Z

    .line 32
    .line 33
    iget-boolean v6, p0, Lla/g;->g:Z

    .line 34
    .line 35
    iget-boolean v7, p0, Lla/g;->h:Z

    .line 36
    .line 37
    iget-boolean v8, p0, Lla/g;->j:Z

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, Lla/I;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;Lz0/D1;LI/c;ZZZZLmh/w;Lz0/D1;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
