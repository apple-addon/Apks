.class public final synthetic LS/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lai/f;


# direct methods
.method public synthetic constructor <init>(LO0/i;LO0/e;LH0/h;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LS/s;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/s;->b:LO0/i;

    iput-object p2, p0, LS/s;->e:Ljava/lang/Object;

    iput-object p3, p0, LS/s;->f:Lai/f;

    iput p4, p0, LS/s;->c:I

    iput p5, p0, LS/s;->d:I

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LO0/i;Loi/a;II)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LS/s;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/s;->e:Ljava/lang/Object;

    iput-object p2, p0, LS/s;->b:LO0/i;

    iput-object p3, p0, LS/s;->f:Lai/f;

    iput p4, p0, LS/s;->c:I

    iput p5, p0, LS/s;->d:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LS/s;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v4, p1

    .line 7
    check-cast v4, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p1, p0, LS/s;->c:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    iget-object p1, p0, LS/s;->f:Lai/f;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    check-cast v3, Loi/a;

    .line 26
    .line 27
    iget v6, p0, LS/s;->d:I

    .line 28
    .line 29
    iget-object p1, p0, LS/s;->e:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v1, p1

    .line 32
    check-cast v1, Loi/a;

    .line 33
    .line 34
    iget-object v2, p0, LS/s;->b:LO0/i;

    .line 35
    .line 36
    invoke-static/range {v1 .. v6}, Lcb/b0;->c(Loi/a;LO0/i;Loi/a;Lz0/n;II)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    move-object v3, p1

    .line 43
    check-cast v3, Lz0/n;

    .line 44
    .line 45
    check-cast p2, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    iget p1, p0, LS/s;->c:I

    .line 51
    .line 52
    or-int/lit8 p1, p1, 0x1

    .line 53
    .line 54
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    iget-object p1, p0, LS/s;->f:Lai/f;

    .line 59
    .line 60
    move-object v2, p1

    .line 61
    check-cast v2, LH0/h;

    .line 62
    .line 63
    iget v5, p0, LS/s;->d:I

    .line 64
    .line 65
    iget-object v0, p0, LS/s;->b:LO0/i;

    .line 66
    .line 67
    iget-object p0, p0, LS/s;->e:Ljava/lang/Object;

    .line 68
    .line 69
    move-object v1, p0

    .line 70
    check-cast v1, LO0/e;

    .line 71
    .line 72
    invoke-static/range {v0 .. v5}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
