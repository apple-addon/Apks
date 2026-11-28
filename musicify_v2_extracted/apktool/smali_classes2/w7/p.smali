.class public final synthetic Lw7/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LS/x0;

.field public final synthetic b:Lq7/k;

.field public final synthetic c:Lq7/j;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:Lkotlin/Pair;

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/p;

.field public final synthetic k:Loi/l;


# direct methods
.method public synthetic constructor <init>(LS/x0;Lq7/k;Lq7/j;LH0/h;LH0/h;Lkotlin/Pair;Loi/a;Loi/a;Loi/p;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/p;->a:LS/x0;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/p;->b:Lq7/k;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/p;->c:Lq7/j;

    .line 9
    .line 10
    iput-object p4, p0, Lw7/p;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lw7/p;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw7/p;->f:Lkotlin/Pair;

    .line 15
    .line 16
    iput-object p7, p0, Lw7/p;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lw7/p;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lw7/p;->j:Loi/p;

    .line 21
    .line 22
    iput-object p10, p0, Lw7/p;->k:Loi/l;

    .line 23
    .line 24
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
    const p1, 0x6006c01

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v11

    .line 16
    iget-object v0, p0, Lw7/p;->a:LS/x0;

    .line 17
    .line 18
    iget-object v1, p0, Lw7/p;->b:Lq7/k;

    .line 19
    .line 20
    iget-object v3, p0, Lw7/p;->d:LH0/h;

    .line 21
    .line 22
    iget-object v4, p0, Lw7/p;->e:LH0/h;

    .line 23
    .line 24
    iget-object v5, p0, Lw7/p;->f:Lkotlin/Pair;

    .line 25
    .line 26
    iget-object v8, p0, Lw7/p;->j:Loi/p;

    .line 27
    .line 28
    iget-object v9, p0, Lw7/p;->k:Loi/l;

    .line 29
    .line 30
    iget-object v2, p0, Lw7/p;->c:Lq7/j;

    .line 31
    .line 32
    iget-object v6, p0, Lw7/p;->g:Loi/a;

    .line 33
    .line 34
    iget-object v7, p0, Lw7/p;->h:Loi/a;

    .line 35
    .line 36
    invoke-static/range {v0 .. v11}, Lw7/C;->a(LS/x0;Lq7/k;Lq7/j;LH0/h;LH0/h;Lkotlin/Pair;Loi/a;Loi/a;Loi/p;Loi/l;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
