.class public final synthetic LU/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LU/L;

.field public final synthetic c:LS/T0;

.field public final synthetic d:LS/e$m;

.field public final synthetic e:LO0/e$a;

.field public final synthetic f:LO/C;

.field public final synthetic g:Z

.field public final synthetic h:LK/X0;

.field public final synthetic j:Loi/l;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU/b;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LU/b;->b:LU/L;

    .line 7
    .line 8
    iput-object p3, p0, LU/b;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, LU/b;->d:LS/e$m;

    .line 11
    .line 12
    iput-object p5, p0, LU/b;->e:LO0/e$a;

    .line 13
    .line 14
    iput-object p6, p0, LU/b;->f:LO/C;

    .line 15
    .line 16
    iput-boolean p7, p0, LU/b;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, LU/b;->h:LK/X0;

    .line 19
    .line 20
    iput-object p9, p0, LU/b;->j:Loi/l;

    .line 21
    .line 22
    iput p10, p0, LU/b;->k:I

    .line 23
    .line 24
    iput p11, p0, LU/b;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    iget p1, p0, LU/b;->k:I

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
    iget-object v8, p0, LU/b;->j:Loi/l;

    .line 18
    .line 19
    iget v11, p0, LU/b;->l:I

    .line 20
    .line 21
    iget-object v0, p0, LU/b;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LU/b;->b:LU/L;

    .line 24
    .line 25
    iget-object v2, p0, LU/b;->c:LS/T0;

    .line 26
    .line 27
    iget-object v3, p0, LU/b;->d:LS/e$m;

    .line 28
    .line 29
    iget-object v4, p0, LU/b;->e:LO0/e$a;

    .line 30
    .line 31
    iget-object v5, p0, LU/b;->f:LO/C;

    .line 32
    .line 33
    iget-boolean v6, p0, LU/b;->g:Z

    .line 34
    .line 35
    iget-object v7, p0, LU/b;->h:LK/X0;

    .line 36
    .line 37
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
