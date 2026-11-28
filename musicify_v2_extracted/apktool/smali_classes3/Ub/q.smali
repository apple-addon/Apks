.class public final synthetic LUb/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lla/r0;

.field public final synthetic c:LO0/e;

.field public final synthetic d:LH0/h;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Lla/r0;LO0/e;LH0/h;II)V
    .locals 0

    .line 1
    sget p5, Lla/F1;->a:F

    .line 2
    .line 3
    sget p5, Lla/F1;->a:F

    .line 4
    .line 5
    sget p5, Lla/F1;->a:F

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LUb/q;->a:LO0/i;

    .line 11
    .line 12
    iput-object p2, p0, LUb/q;->b:Lla/r0;

    .line 13
    .line 14
    iput-object p3, p0, LUb/q;->c:LO0/e;

    .line 15
    .line 16
    iput-object p4, p0, LUb/q;->d:LH0/h;

    .line 17
    .line 18
    iput p6, p0, LUb/q;->e:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const p1, 0x186d81

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    iget-object v1, p0, LUb/q;->b:Lla/r0;

    .line 17
    .line 18
    sget p1, Lla/F1;->a:F

    .line 19
    .line 20
    sget p1, Lla/F1;->a:F

    .line 21
    .line 22
    sget p1, Lla/F1;->a:F

    .line 23
    .line 24
    iget-object v3, p0, LUb/q;->d:LH0/h;

    .line 25
    .line 26
    iget v6, p0, LUb/q;->e:I

    .line 27
    .line 28
    iget-object v0, p0, LUb/q;->a:LO0/i;

    .line 29
    .line 30
    iget-object v2, p0, LUb/q;->c:LO0/e;

    .line 31
    .line 32
    invoke-static/range {v0 .. v6}, LUb/r;->a(LO0/i;Lla/r0;LO0/e;LH0/h;Lz0/n;II)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
