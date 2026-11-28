.class public final synthetic LBa/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LBa/j0;

.field public final synthetic b:LU/L;

.field public final synthetic c:I

.field public final synthetic d:Z

.field public final synthetic e:Loi/l;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LBa/j0;LU/L;IZLoi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/e0;->a:LBa/j0;

    .line 5
    .line 6
    iput-object p2, p0, LBa/e0;->b:LU/L;

    .line 7
    .line 8
    iput p3, p0, LBa/e0;->c:I

    .line 9
    .line 10
    iput-boolean p4, p0, LBa/e0;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LBa/e0;->e:Loi/l;

    .line 13
    .line 14
    iput p6, p0, LBa/e0;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LBa/e0;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-boolean v3, p0, LBa/e0;->d:Z

    .line 18
    .line 19
    iget-object v4, p0, LBa/e0;->e:Loi/l;

    .line 20
    .line 21
    iget-object v0, p0, LBa/e0;->a:LBa/j0;

    .line 22
    .line 23
    iget-object v1, p0, LBa/e0;->b:LU/L;

    .line 24
    .line 25
    iget v2, p0, LBa/e0;->c:I

    .line 26
    .line 27
    invoke-virtual/range {v0 .. v6}, LBa/j0;->e(LU/L;IZLoi/l;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
