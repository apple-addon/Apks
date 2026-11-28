.class public final synthetic LBa/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LBa/C;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LBa/l0;

.field public final synthetic d:LH0/h;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LBa/C;Lz0/t0;LBa/l0;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/m;->a:LBa/C;

    .line 5
    .line 6
    iput-object p2, p0, LBa/m;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, LBa/m;->c:LBa/l0;

    .line 9
    .line 10
    iput-object p4, p0, LBa/m;->d:LH0/h;

    .line 11
    .line 12
    iput p5, p0, LBa/m;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LBa/m;->e:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v3, p0, LBa/m;->d:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, LBa/m;->a:LBa/C;

    .line 20
    .line 21
    iget-object v1, p0, LBa/m;->b:Lz0/t0;

    .line 22
    .line 23
    iget-object v2, p0, LBa/m;->c:LBa/l0;

    .line 24
    .line 25
    invoke-virtual/range {v0 .. v5}, LBa/C;->b(Lz0/t0;LBa/l0;LH0/h;Lz0/n;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
