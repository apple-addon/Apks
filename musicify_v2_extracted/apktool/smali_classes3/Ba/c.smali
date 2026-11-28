.class public final synthetic LBa/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V
    .locals 0

    .line 1
    iput p6, p0, LBa/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/c;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LBa/c;->e:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LBa/c;->f:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LBa/c;->b:Loi/a;

    .line 10
    .line 11
    iput p5, p0, LBa/c;->c:I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LBa/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p1, p0, LBa/c;->c:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget-object p1, p0, LBa/c;->f:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    check-cast v3, Lmh/w;

    .line 26
    .line 27
    iget-object v4, p0, LBa/c;->b:Loi/a;

    .line 28
    .line 29
    iget-object p1, p0, LBa/c;->d:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v1, p1

    .line 32
    check-cast v1, LO0/i$a;

    .line 33
    .line 34
    iget-object p0, p0, LBa/c;->e:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v2, p0

    .line 37
    check-cast v2, Ljava/lang/String;

    .line 38
    .line 39
    invoke-static/range {v1 .. v6}, Lla/t0;->c(LO0/i$a;Ljava/lang/String;Lmh/w;Loi/a;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    move-object v4, p1

    .line 46
    check-cast v4, Lz0/n;

    .line 47
    .line 48
    check-cast p2, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    iget p1, p0, LBa/c;->c:I

    .line 54
    .line 55
    or-int/lit8 p1, p1, 0x1

    .line 56
    .line 57
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    iget-object p1, p0, LBa/c;->f:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v2, p1

    .line 64
    check-cast v2, LS/R0;

    .line 65
    .line 66
    iget-object v3, p0, LBa/c;->b:Loi/a;

    .line 67
    .line 68
    iget-object p1, p0, LBa/c;->d:Ljava/lang/Object;

    .line 69
    .line 70
    move-object v0, p1

    .line 71
    check-cast v0, LBa/C;

    .line 72
    .line 73
    iget-object p0, p0, LBa/c;->e:Ljava/lang/Object;

    .line 74
    .line 75
    move-object v1, p0

    .line 76
    check-cast v1, LO0/i;

    .line 77
    .line 78
    invoke-virtual/range {v0 .. v5}, LBa/C;->g(LO0/i;LS/R0;Loi/a;Lz0/n;I)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
