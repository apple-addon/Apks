.class public final synthetic La9/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;LH0/h;II)V
    .locals 0

    .line 1
    const/4 p3, 0x0

    iput p3, p0, La9/q;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La9/q;->c:Ljava/lang/Object;

    iput-object p2, p0, La9/q;->d:Ljava/lang/Object;

    iput p4, p0, La9/q;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lla/d;Ljava/lang/String;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, La9/q;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La9/q;->c:Ljava/lang/Object;

    iput-object p2, p0, La9/q;->d:Ljava/lang/Object;

    iput p3, p0, La9/q;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, La9/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-object v4, p2

    .line 13
    check-cast v4, Ljava/util/List;

    .line 14
    .line 15
    const-string p1, "list"

    .line 16
    .line 17
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, La9/q;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lla/d;

    .line 23
    .line 24
    iget-object v1, p1, Lla/d;->h:Lla/b0;

    .line 25
    .line 26
    iget p1, p0, La9/q;->b:I

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    const-string v2, "FEATURED_CONTENT"

    .line 33
    .line 34
    iget-object p0, p0, La9/q;->d:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v3, p0

    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual/range {v1 .. v6}, Lla/b0;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    const/16 p2, 0x31

    .line 53
    .line 54
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iget-object v0, p0, La9/q;->d:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, LH0/h;

    .line 61
    .line 62
    iget v1, p0, La9/q;->b:I

    .line 63
    .line 64
    iget-object p0, p0, La9/q;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LO0/i;

    .line 67
    .line 68
    invoke-static {p0, v0, p1, p2, v1}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
