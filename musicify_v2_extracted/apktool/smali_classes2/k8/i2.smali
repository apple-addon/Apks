.class public final synthetic Lk8/i2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lai/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V
    .locals 0

    .line 1
    iput p6, p0, Lk8/i2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lk8/i2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lk8/i2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lk8/i2;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lk8/i2;->e:Lai/f;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lk8/i2;->a:I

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
    const/16 p1, 0xc31

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-object p1, p0, Lk8/i2;->b:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Lv7/F;

    .line 24
    .line 25
    iget-object p1, p0, Lk8/i2;->d:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v3, p1

    .line 28
    check-cast v3, LB7/f;

    .line 29
    .line 30
    iget-object p1, p0, Lk8/i2;->e:Lai/f;

    .line 31
    .line 32
    move-object v4, p1

    .line 33
    check-cast v4, LH0/h;

    .line 34
    .line 35
    iget-object p0, p0, Lk8/i2;->c:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v2, p0

    .line 38
    check-cast v2, LB7/c;

    .line 39
    .line 40
    invoke-static/range {v1 .. v6}, Lv7/E;->d(Lv7/F;LB7/c;LB7/f;LH0/h;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    move-object v4, p1

    .line 47
    check-cast v4, Lz0/n;

    .line 48
    .line 49
    check-cast p2, Ljava/lang/Integer;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    iget-object p1, p0, Lk8/i2;->d:Ljava/lang/Object;

    .line 60
    .line 61
    move-object v2, p1

    .line 62
    check-cast v2, Loi/l;

    .line 63
    .line 64
    iget-object p1, p0, Lk8/i2;->e:Lai/f;

    .line 65
    .line 66
    move-object v3, p1

    .line 67
    check-cast v3, Loi/l;

    .line 68
    .line 69
    iget-object p1, p0, Lk8/i2;->b:Ljava/lang/Object;

    .line 70
    .line 71
    move-object v0, p1

    .line 72
    check-cast v0, Ljava/util/List;

    .line 73
    .line 74
    iget-object p0, p0, Lk8/i2;->c:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v1, p0

    .line 77
    check-cast v1, Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 78
    .line 79
    invoke-static/range {v0 .. v5}, Lk8/j2;->a(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/l;Loi/l;Lz0/n;I)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
