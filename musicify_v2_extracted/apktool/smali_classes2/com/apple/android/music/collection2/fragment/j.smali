.class public final synthetic Lcom/apple/android/music/collection2/fragment/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:LU/L;

.field public final synthetic c:LS/T0;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:Loi/p;

.field public final synthetic g:Loi/l;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LU/L;LS/T0;LH0/h;LH0/h;Loi/p;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/j;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/j;->b:LU/L;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/j;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/j;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection2/fragment/j;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection2/fragment/j;->f:Loi/p;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection2/fragment/j;->g:Loi/l;

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/android/music/collection2/fragment/j;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 10
    .line 11
    iget p1, p0, Lcom/apple/android/music/collection2/fragment/j;->h:I

    .line 12
    .line 13
    or-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v8

    .line 19
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/j;->b:LU/L;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/j;->c:LS/T0;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/apple/android/music/collection2/fragment/j;->e:LH0/h;

    .line 24
    .line 25
    iget-object v5, p0, Lcom/apple/android/music/collection2/fragment/j;->f:Loi/p;

    .line 26
    .line 27
    iget-object v6, p0, Lcom/apple/android/music/collection2/fragment/j;->g:Loi/l;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/j;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/apple/android/music/collection2/fragment/j;->d:LH0/h;

    .line 32
    .line 33
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->v1(LU/L;LS/T0;LH0/h;LH0/h;Loi/p;Loi/l;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
