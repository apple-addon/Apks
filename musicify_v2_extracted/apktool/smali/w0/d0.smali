.class public final synthetic Lw0/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Loi/a;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Z

.field public final synthetic f:LH0/h;

.field public final synthetic g:LV0/f0;

.field public final synthetic h:Lw0/V3;

.field public final synthetic j:Lw0/Y3;

.field public final synthetic k:LK/M;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(ZLoi/a;LH0/h;LO0/i;ZLH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/d0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/d0;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/d0;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/d0;->d:LO0/i;

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/d0;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/d0;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/d0;->g:LV0/f0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/d0;->h:Lw0/V3;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/d0;->j:Lw0/Y3;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/d0;->k:LK/M;

    .line 23
    .line 24
    iput p11, p0, Lw0/d0;->l:I

    .line 25
    .line 26
    iput p12, p0, Lw0/d0;->x:I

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
    iget p1, p0, Lw0/d0;->l:I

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
    iget-object v2, p0, Lw0/d0;->c:LH0/h;

    .line 18
    .line 19
    iget-object v7, p0, Lw0/d0;->h:Lw0/V3;

    .line 20
    .line 21
    iget-object v9, p0, Lw0/d0;->k:LK/M;

    .line 22
    .line 23
    iget v12, p0, Lw0/d0;->x:I

    .line 24
    .line 25
    iget-boolean v0, p0, Lw0/d0;->a:Z

    .line 26
    .line 27
    iget-object v1, p0, Lw0/d0;->b:Loi/a;

    .line 28
    .line 29
    iget-object v3, p0, Lw0/d0;->d:LO0/i;

    .line 30
    .line 31
    iget-boolean v4, p0, Lw0/d0;->e:Z

    .line 32
    .line 33
    iget-object v5, p0, Lw0/d0;->f:LH0/h;

    .line 34
    .line 35
    iget-object v6, p0, Lw0/d0;->g:LV0/f0;

    .line 36
    .line 37
    iget-object v8, p0, Lw0/d0;->j:Lw0/Y3;

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, Lw0/l0;->b(ZLoi/a;LH0/h;LO0/i;ZLH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
