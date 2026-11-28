.class public final synthetic LS/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/util/List;I)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    iput p3, p0, LS/r;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/r;->b:Ljava/lang/Object;

    iput-object p2, p0, LS/r;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lm1/a0;LH0/h;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LS/r;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/r;->b:Ljava/lang/Object;

    iput-object p2, p0, LS/r;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LS/r;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LS/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget p0, p0, LS/r;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lz0/n;

    .line 12
    .line 13
    check-cast p2, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 19
    .line 20
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 25
    .line 26
    check-cast v0, Ljava/util/List;

    .line 27
    .line 28
    invoke-virtual {v1, v0, p1, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->v1(Ljava/util/List;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, Lm1/N0;

    .line 35
    .line 36
    check-cast p2, LO1/a;

    .line 37
    .line 38
    new-instance p0, LS/w;

    .line 39
    .line 40
    iget-wide v3, p2, LO1/a;->a:J

    .line 41
    .line 42
    invoke-direct {p0, p1, v3, v4}, LS/w;-><init>(Lm1/N0;J)V

    .line 43
    .line 44
    .line 45
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    new-instance v4, LS/t;

    .line 48
    .line 49
    check-cast v0, LH0/h;

    .line 50
    .line 51
    invoke-direct {v4, v0, p0}, LS/t;-><init>(LH0/h;LS/w;)V

    .line 52
    .line 53
    .line 54
    new-instance p0, LH0/h;

    .line 55
    .line 56
    const v0, -0x19bf96da

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, v0, v4, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, v3, p0}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast v1, Lm1/a0;

    .line 67
    .line 68
    iget-wide v2, p2, LO1/a;->a:J

    .line 69
    .line 70
    invoke-interface {v1, p1, p0, v2, v3}, Lm1/a0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
