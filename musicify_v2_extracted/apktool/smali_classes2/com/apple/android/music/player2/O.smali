.class public final synthetic Lcom/apple/android/music/player2/O;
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
    iput p2, p0, Lcom/apple/android/music/player2/O;->a:I

    iput-object p3, p0, Lcom/apple/android/music/player2/O;->b:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/android/music/player2/O;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>([Lei/e;Lkotlin/jvm/internal/D;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lcom/apple/android/music/player2/O;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player2/O;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/player2/O;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/player2/O;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lkotlin/Unit;

    .line 7
    .line 8
    check-cast p2, Lei/e$a;

    .line 9
    .line 10
    const-string v0, "<unused var>"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p1, "element"

    .line 16
    .line 17
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/player2/O;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lkotlin/jvm/internal/D;

    .line 23
    .line 24
    iget v0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 25
    .line 26
    add-int/lit8 v1, v0, 0x1

    .line 27
    .line 28
    iput v1, p1, Lkotlin/jvm/internal/D;->a:I

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/player2/O;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, [Lei/e;

    .line 33
    .line 34
    aput-object p2, p0, v0

    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 40
    .line 41
    check-cast p2, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    const/4 p2, 0x1

    .line 47
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    iget-object v0, p0, Lcom/apple/android/music/player2/O;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, LO0/i;

    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/player2/O;->c:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Lcom/apple/android/music/ui/modal/b1;

    .line 58
    .line 59
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/ui/modal/D;->b(LO0/i;Lcom/apple/android/music/ui/modal/b1;Lz0/n;I)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 66
    .line 67
    check-cast p2, Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    const/4 p2, 0x1

    .line 73
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    iget-object v0, p0, Lcom/apple/android/music/player2/O;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Loi/a;

    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/player2/O;->c:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p0, Loi/a;

    .line 84
    .line 85
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/player2/Y;->a(Loi/a;Loi/a;Lz0/n;I)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
