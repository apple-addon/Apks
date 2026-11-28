.class public final synthetic LV/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LV/b$a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LV/Z;

.field public final synthetic d:LS/T0;

.field public final synthetic e:LS/e$m;

.field public final synthetic f:LS/e$e;

.field public final synthetic g:LO/C;

.field public final synthetic h:Z

.field public final synthetic j:LK/X0;

.field public final synthetic k:Loi/l;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/f;->a:LV/b$a;

    .line 5
    .line 6
    iput-object p2, p0, LV/f;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LV/f;->c:LV/Z;

    .line 9
    .line 10
    iput-object p4, p0, LV/f;->d:LS/T0;

    .line 11
    .line 12
    iput-object p5, p0, LV/f;->e:LS/e$m;

    .line 13
    .line 14
    iput-object p6, p0, LV/f;->f:LS/e$e;

    .line 15
    .line 16
    iput-object p7, p0, LV/f;->g:LO/C;

    .line 17
    .line 18
    iput-boolean p8, p0, LV/f;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, LV/f;->j:LK/X0;

    .line 21
    .line 22
    iput-object p10, p0, LV/f;->k:Loi/l;

    .line 23
    .line 24
    iput p11, p0, LV/f;->l:I

    .line 25
    .line 26
    iput p12, p0, LV/f;->x:I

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
    iget p1, p0, LV/f;->l:I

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
    iget-object v0, p0, LV/f;->a:LV/b$a;

    .line 18
    .line 19
    iget-object v3, p0, LV/f;->d:LS/T0;

    .line 20
    .line 21
    iget-object v5, p0, LV/f;->f:LS/e$e;

    .line 22
    .line 23
    iget-object v9, p0, LV/f;->k:Loi/l;

    .line 24
    .line 25
    iget v12, p0, LV/f;->x:I

    .line 26
    .line 27
    iget-object v1, p0, LV/f;->b:LO0/i;

    .line 28
    .line 29
    iget-object v2, p0, LV/f;->c:LV/Z;

    .line 30
    .line 31
    iget-object v4, p0, LV/f;->e:LS/e$m;

    .line 32
    .line 33
    iget-object v6, p0, LV/f;->g:LO/C;

    .line 34
    .line 35
    iget-boolean v7, p0, LV/f;->h:Z

    .line 36
    .line 37
    iget-object v8, p0, LV/f;->j:LK/X0;

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, LV/h;->a(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
