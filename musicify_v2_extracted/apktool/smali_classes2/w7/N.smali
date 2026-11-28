.class public final synthetic Lw7/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lq7/k;

.field public final synthetic c:Lq7/j;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Z

.field public final synthetic k:LH0/h;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IIZLoi/a;Loi/l;ZLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/N;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/N;->b:Lq7/k;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/N;->c:Lq7/j;

    .line 9
    .line 10
    iput p4, p0, Lw7/N;->d:I

    .line 11
    .line 12
    iput p5, p0, Lw7/N;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lw7/N;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lw7/N;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lw7/N;->h:Loi/l;

    .line 19
    .line 20
    iput-boolean p9, p0, Lw7/N;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lw7/N;->k:LH0/h;

    .line 23
    .line 24
    iput p11, p0, Lw7/N;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw7/N;->l:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-object v0, p0, Lw7/N;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    iget-object v1, p0, Lw7/N;->b:Lq7/k;

    .line 20
    .line 21
    iget-object v9, p0, Lw7/N;->k:LH0/h;

    .line 22
    .line 23
    iget-object v2, p0, Lw7/N;->c:Lq7/j;

    .line 24
    .line 25
    iget v3, p0, Lw7/N;->d:I

    .line 26
    .line 27
    iget v4, p0, Lw7/N;->e:I

    .line 28
    .line 29
    iget-boolean v5, p0, Lw7/N;->f:Z

    .line 30
    .line 31
    iget-object v6, p0, Lw7/N;->g:Loi/a;

    .line 32
    .line 33
    iget-object v7, p0, Lw7/N;->h:Loi/l;

    .line 34
    .line 35
    iget-boolean v8, p0, Lw7/N;->j:Z

    .line 36
    .line 37
    invoke-static/range {v0 .. v11}, Lw7/W;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IIZLoi/a;Loi/l;ZLH0/h;Lz0/n;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
