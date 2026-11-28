.class public final synthetic Lw0/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Z

.field public final synthetic d:LV0/f0;

.field public final synthetic e:Lw0/B;

.field public final synthetic f:LK/M;

.field public final synthetic g:LS/T0;

.field public final synthetic h:LQ/k;

.field public final synthetic j:LH0/h;


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LK/M;LS/T0;LQ/k;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/G;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/G;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/G;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/G;->d:LV0/f0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/G;->e:Lw0/B;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/G;->f:LK/M;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/G;->g:LS/T0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/G;->h:LQ/k;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/G;->j:LH0/h;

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
    const p1, 0x36c00001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v10

    .line 16
    iget-object v4, p0, Lw0/G;->e:Lw0/B;

    .line 17
    .line 18
    iget-object v8, p0, Lw0/G;->j:LH0/h;

    .line 19
    .line 20
    iget-object v0, p0, Lw0/G;->a:Loi/a;

    .line 21
    .line 22
    iget-object v1, p0, Lw0/G;->b:LO0/i;

    .line 23
    .line 24
    iget-boolean v2, p0, Lw0/G;->c:Z

    .line 25
    .line 26
    iget-object v3, p0, Lw0/G;->d:LV0/f0;

    .line 27
    .line 28
    iget-object v5, p0, Lw0/G;->f:LK/M;

    .line 29
    .line 30
    iget-object v6, p0, Lw0/G;->g:LS/T0;

    .line 31
    .line 32
    iget-object v7, p0, Lw0/G;->h:LQ/k;

    .line 33
    .line 34
    invoke-static/range {v0 .. v10}, Lw0/L;->b(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LK/M;LS/T0;LQ/k;LH0/h;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
