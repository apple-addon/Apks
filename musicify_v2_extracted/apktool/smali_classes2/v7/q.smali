.class public final synthetic Lv7/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i$a;

.field public final synthetic b:Ls7/b;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

.field public final synthetic d:LB7/c;

.field public final synthetic e:Lmh/w;

.field public final synthetic f:J

.field public final synthetic g:LS/e$e;

.field public final synthetic h:F

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LO0/i$a;Ls7/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;JLS/e$e;FI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/q;->a:LO0/i$a;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/q;->b:Ls7/b;

    .line 7
    .line 8
    iput-object p3, p0, Lv7/q;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 9
    .line 10
    iput-object p4, p0, Lv7/q;->d:LB7/c;

    .line 11
    .line 12
    iput-object p5, p0, Lv7/q;->e:Lmh/w;

    .line 13
    .line 14
    iput-wide p6, p0, Lv7/q;->f:J

    .line 15
    .line 16
    iput-object p8, p0, Lv7/q;->g:LS/e$e;

    .line 17
    .line 18
    iput p9, p0, Lv7/q;->h:F

    .line 19
    .line 20
    iput p10, p0, Lv7/q;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lv7/q;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget-object v4, p0, Lv7/q;->e:Lmh/w;

    .line 18
    .line 19
    iget-object v7, p0, Lv7/q;->g:LS/e$e;

    .line 20
    .line 21
    iget v8, p0, Lv7/q;->h:F

    .line 22
    .line 23
    iget-object v0, p0, Lv7/q;->a:LO0/i$a;

    .line 24
    .line 25
    iget-object v1, p0, Lv7/q;->b:Ls7/b;

    .line 26
    .line 27
    iget-object v2, p0, Lv7/q;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 28
    .line 29
    iget-object v3, p0, Lv7/q;->d:LB7/c;

    .line 30
    .line 31
    iget-wide v5, p0, Lv7/q;->f:J

    .line 32
    .line 33
    invoke-static/range {v0 .. v10}, Lv7/r;->b(LO0/i$a;Ls7/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;JLS/e$e;FLz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
