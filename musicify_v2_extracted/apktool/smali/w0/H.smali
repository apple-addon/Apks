.class public final synthetic Lw0/H;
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

.field public final synthetic f:Lw0/F;

.field public final synthetic g:LK/M;

.field public final synthetic h:LS/T0;

.field public final synthetic j:LQ/k;

.field public final synthetic k:Loi/q;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/H;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/H;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/H;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/H;->d:LV0/f0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/H;->e:Lw0/B;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/H;->f:Lw0/F;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/H;->g:LK/M;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/H;->h:LS/T0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/H;->j:LQ/k;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/H;->k:Loi/q;

    .line 23
    .line 24
    iput p11, p0, Lw0/H;->l:I

    .line 25
    .line 26
    iput p12, p0, Lw0/H;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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
    iget p1, p0, Lw0/H;->l:I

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
    iget-object v9, p0, Lw0/H;->k:Loi/q;

    .line 18
    .line 19
    iget v12, p0, Lw0/H;->x:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/H;->a:Loi/a;

    .line 22
    .line 23
    iget-object v1, p0, Lw0/H;->b:LO0/i;

    .line 24
    .line 25
    iget-boolean v2, p0, Lw0/H;->c:Z

    .line 26
    .line 27
    iget-object v3, p0, Lw0/H;->d:LV0/f0;

    .line 28
    .line 29
    iget-object v4, p0, Lw0/H;->e:Lw0/B;

    .line 30
    .line 31
    iget-object v5, p0, Lw0/H;->f:Lw0/F;

    .line 32
    .line 33
    iget-object v6, p0, Lw0/H;->g:LK/M;

    .line 34
    .line 35
    iget-object v7, p0, Lw0/H;->h:LS/T0;

    .line 36
    .line 37
    iget-object v8, p0, Lw0/H;->j:LQ/k;

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
