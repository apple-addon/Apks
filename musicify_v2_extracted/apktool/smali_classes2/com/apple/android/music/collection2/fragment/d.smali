.class public final synthetic Lcom/apple/android/music/collection2/fragment/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:LB7/e;

.field public final synthetic c:LA7/a$a;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Lt7/e;

.field public final synthetic f:LU/L;

.field public final synthetic g:F

.field public final synthetic h:Lmh/w;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/d;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/d;->b:LB7/e;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/d;->c:LA7/a$a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/d;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection2/fragment/d;->e:Lt7/e;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection2/fragment/d;->f:LU/L;

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/collection2/fragment/d;->g:F

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/collection2/fragment/d;->h:Lmh/w;

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/android/music/collection2/fragment/d;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    sget p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 10
    .line 11
    iget p1, p0, Lcom/apple/android/music/collection2/fragment/d;->j:I

    .line 12
    .line 13
    or-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v9

    .line 19
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/d;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/d;->b:LB7/e;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/d;->c:LA7/a$a;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/apple/android/music/collection2/fragment/d;->d:Ljava/util/List;

    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/collection2/fragment/d;->e:Lt7/e;

    .line 28
    .line 29
    iget-object v5, p0, Lcom/apple/android/music/collection2/fragment/d;->f:LU/L;

    .line 30
    .line 31
    iget v6, p0, Lcom/apple/android/music/collection2/fragment/d;->g:F

    .line 32
    .line 33
    iget-object v7, p0, Lcom/apple/android/music/collection2/fragment/d;->h:Lmh/w;

    .line 34
    .line 35
    invoke-virtual/range {v0 .. v9}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
