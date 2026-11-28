.class public final synthetic LUa/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, LUa/V;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LUa/V;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LUa/V;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LUa/V;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LUa/V;->a:I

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
    iget-object v0, p0, LUa/V;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 21
    .line 22
    iget-object v1, p0, LUa/V;->d:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Loi/l;

    .line 25
    .line 26
    iget-object p0, p0, LUa/V;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LO0/i;

    .line 29
    .line 30
    invoke-static {p0, v0, v1, p1, p2}, Lwa/v;->b(LO0/i;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    const/4 p2, 0x1

    .line 37
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iget-object v0, p0, LUa/V;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 44
    .line 45
    iget-object v1, p0, LUa/V;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, LO0/i;

    .line 48
    .line 49
    iget-object p0, p0, LUa/V;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v0, v1, p0, p1, p2}, Lla/B1;->b(Lcom/apple/android/music/mediaapi/models/Concert;LO0/i;Ljava/lang/String;Lz0/n;I)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_1
    const/16 p2, 0x181

    .line 60
    .line 61
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    iget-object v0, p0, LUa/V;->d:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, LH0/h;

    .line 68
    .line 69
    iget-object v1, p0, LUa/V;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, Loi/a;

    .line 72
    .line 73
    iget-object p0, p0, LUa/V;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Loi/a;

    .line 76
    .line 77
    invoke-static {v1, p0, v0, p1, p2}, LUa/X;->b(Loi/a;Loi/a;LH0/h;Lz0/n;I)V

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
