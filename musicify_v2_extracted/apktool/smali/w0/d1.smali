.class public final synthetic Lw0/d1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LU/L;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Lx0/M;

.field public final synthetic g:Lui/f;

.field public final synthetic h:Lw0/H0;

.field public final synthetic j:Lw0/Z3;

.field public final synthetic k:Lw0/F0;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LU/L;Ljava/lang/Long;Ljava/lang/Long;Loi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/d1;->a:LU/L;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/d1;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/d1;->c:Ljava/lang/Long;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/d1;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/d1;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/d1;->f:Lx0/M;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/d1;->g:Lui/f;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/d1;->h:Lw0/H0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/d1;->j:Lw0/Z3;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/d1;->k:Lw0/F0;

    .line 23
    .line 24
    iput p11, p0, Lw0/d1;->l:I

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
    iget p1, p0, Lw0/d1;->l:I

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
    iget-object v9, p0, Lw0/d1;->k:Lw0/F0;

    .line 18
    .line 19
    iget-object v0, p0, Lw0/d1;->a:LU/L;

    .line 20
    .line 21
    iget-object v1, p0, Lw0/d1;->b:Ljava/lang/Long;

    .line 22
    .line 23
    iget-object v2, p0, Lw0/d1;->c:Ljava/lang/Long;

    .line 24
    .line 25
    iget-object v3, p0, Lw0/d1;->d:Loi/p;

    .line 26
    .line 27
    iget-object v4, p0, Lw0/d1;->e:Loi/l;

    .line 28
    .line 29
    iget-object v5, p0, Lw0/d1;->f:Lx0/M;

    .line 30
    .line 31
    iget-object v6, p0, Lw0/d1;->g:Lui/f;

    .line 32
    .line 33
    iget-object v7, p0, Lw0/d1;->h:Lw0/H0;

    .line 34
    .line 35
    iget-object v8, p0, Lw0/d1;->j:Lw0/Z3;

    .line 36
    .line 37
    invoke-static/range {v0 .. v11}, Lw0/h1;->d(LU/L;Ljava/lang/Long;Ljava/lang/Long;Loi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;Lz0/n;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
