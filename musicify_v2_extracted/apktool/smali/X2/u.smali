.class public final synthetic LX2/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX2/u;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LX2/u;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, LX2/u;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LX2/u;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, LX2/u;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LO0/i$a;

    .line 21
    .line 22
    iget-object p0, p0, LX2/u;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p2, v0, p0, p1}, Lwa/y0;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    const/4 p2, 0x7

    .line 33
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    iget-object v0, p0, LX2/u;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, LH0/h;

    .line 40
    .line 41
    iget-object p0, p0, LX2/u;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lw0/A5;

    .line 44
    .line 45
    invoke-virtual {p0, v0, p1, p2}, Lw0/A5;->a(LH0/h;Lz0/n;I)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_1
    const/16 p2, 0x31

    .line 52
    .line 53
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    iget-object v0, p0, LX2/u;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, LH0/h;

    .line 60
    .line 61
    iget-object p0, p0, LX2/u;->c:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lf3/a;

    .line 64
    .line 65
    invoke-static {p0, v0, p1, p2}, LH1/n;->d(Lf3/a;LH0/h;Lz0/n;I)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
