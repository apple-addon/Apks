.class public final synthetic LV/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LV/Z;

.field public final synthetic c:LV/Q;

.field public final synthetic d:LS/T0;

.field public final synthetic e:LO/C;

.field public final synthetic f:Z

.field public final synthetic g:LK/X0;

.field public final synthetic h:LS/e$m;

.field public final synthetic j:LS/e$e;

.field public final synthetic k:Loi/l;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LV/Z;LV/Q;LS/T0;LO/C;ZLK/X0;LS/e$m;LS/e$e;Loi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/y;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LV/y;->b:LV/Z;

    .line 7
    .line 8
    iput-object p3, p0, LV/y;->c:LV/Q;

    .line 9
    .line 10
    iput-object p4, p0, LV/y;->d:LS/T0;

    .line 11
    .line 12
    iput-object p5, p0, LV/y;->e:LO/C;

    .line 13
    .line 14
    iput-boolean p6, p0, LV/y;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, LV/y;->g:LK/X0;

    .line 17
    .line 18
    iput-object p8, p0, LV/y;->h:LS/e$m;

    .line 19
    .line 20
    iput-object p9, p0, LV/y;->j:LS/e$e;

    .line 21
    .line 22
    iput-object p10, p0, LV/y;->k:Loi/l;

    .line 23
    .line 24
    iput p11, p0, LV/y;->l:I

    .line 25
    .line 26
    iput p12, p0, LV/y;->x:I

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
    iget p1, p0, LV/y;->l:I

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
    iget p1, p0, LV/y;->x:I

    .line 18
    .line 19
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 20
    .line 21
    .line 22
    move-result v12

    .line 23
    iget-object v3, p0, LV/y;->d:LS/T0;

    .line 24
    .line 25
    iget-object v8, p0, LV/y;->j:LS/e$e;

    .line 26
    .line 27
    iget-object v9, p0, LV/y;->k:Loi/l;

    .line 28
    .line 29
    iget-object v0, p0, LV/y;->a:LO0/i;

    .line 30
    .line 31
    iget-object v1, p0, LV/y;->b:LV/Z;

    .line 32
    .line 33
    iget-object v2, p0, LV/y;->c:LV/Q;

    .line 34
    .line 35
    iget-object v4, p0, LV/y;->e:LO/C;

    .line 36
    .line 37
    iget-boolean v5, p0, LV/y;->f:Z

    .line 38
    .line 39
    iget-object v6, p0, LV/y;->g:LK/X0;

    .line 40
    .line 41
    iget-object v7, p0, LV/y;->h:LS/e$m;

    .line 42
    .line 43
    invoke-static/range {v0 .. v12}, LV/D;->a(LO0/i;LV/Z;LV/Q;LS/T0;LO/C;ZLK/X0;LS/e$m;LS/e$e;Loi/l;Lz0/n;II)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
