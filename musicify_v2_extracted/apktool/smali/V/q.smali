.class public final synthetic LV/q;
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
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, LV/q;->a:I

    iput-object p1, p0, LV/q;->c:Ljava/lang/Object;

    iput p2, p0, LV/q;->b:I

    iput-object p3, p0, LV/q;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/Pair;LTa/n;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LV/q;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV/q;->c:Ljava/lang/Object;

    iput-object p2, p0, LV/q;->d:Ljava/lang/Object;

    iput p3, p0, LV/q;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LV/q;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x7

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, LV/q;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Ljava/util/List;

    .line 21
    .line 22
    iget-object v1, p0, LV/q;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, LO0/i;

    .line 25
    .line 26
    iget p0, p0, LV/q;->b:I

    .line 27
    .line 28
    invoke-static {v1, p0, v0, p1, p2}, Lwa/o;->a(LO0/i;ILjava/util/List;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    iget p2, p0, LV/q;->b:I

    .line 38
    .line 39
    or-int/lit8 p2, p2, 0x1

    .line 40
    .line 41
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object v0, p0, LV/q;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lkotlin/Pair;

    .line 48
    .line 49
    iget-object p0, p0, LV/q;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, LTa/n;

    .line 52
    .line 53
    invoke-static {v0, p0, p1, p2}, LVa/k;->e(Lkotlin/Pair;LTa/n;Lz0/n;I)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const/4 p2, 0x1

    .line 63
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    iget v0, p0, LV/q;->b:I

    .line 68
    .line 69
    iget-object v1, p0, LV/q;->d:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object p0, p0, LV/q;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, LV/r;

    .line 74
    .line 75
    invoke-virtual {p0, v0, v1, p1, p2}, LV/r;->h(ILjava/lang/Object;Lz0/n;I)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
