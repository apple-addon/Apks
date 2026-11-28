.class public final synthetic Lcb/b1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;LH0/h;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcb/b1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/b1;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcb/b1;->d:Ljava/lang/Object;

    iput p3, p0, Lcb/b1;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lcb/b1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/b1;->d:Ljava/lang/Object;

    iput p2, p0, Lcb/b1;->c:I

    iput-object p3, p0, Lcb/b1;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LO0/i;I)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    iput v0, p0, Lcb/b1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/b1;->d:Ljava/lang/Object;

    iput-object p2, p0, Lcb/b1;->b:Ljava/lang/Object;

    iput p3, p0, Lcb/b1;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcb/b1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    check-cast p2, Ljava/util/List;

    .line 13
    .line 14
    const-string v1, "list"

    .line 15
    .line 16
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcb/b1;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lla/d;

    .line 22
    .line 23
    iget-object v1, v1, Lla/d;->i:Lla/c0;

    .line 24
    .line 25
    iget v2, p0, Lcb/b1;->c:I

    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object p0, p0, Lcb/b1;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 38
    .line 39
    invoke-virtual {v1, v2, p0, p2, p1}, Lla/c0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    iget p2, p0, Lcb/b1;->c:I

    .line 53
    .line 54
    or-int/lit8 p2, p2, 0x1

    .line 55
    .line 56
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    iget-object v0, p0, Lcb/b1;->d:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, LH0/h;

    .line 63
    .line 64
    iget-object p0, p0, Lcb/b1;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LO0/i;

    .line 67
    .line 68
    invoke-static {p0, v0, p1, p2}, Lg0/u;->a(LO0/i;LH0/h;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 75
    .line 76
    check-cast p2, Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    iget p2, p0, Lcb/b1;->c:I

    .line 82
    .line 83
    or-int/lit8 p2, p2, 0x1

    .line 84
    .line 85
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    iget-object v0, p0, Lcb/b1;->d:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Loi/a;

    .line 92
    .line 93
    iget-object p0, p0, Lcb/b1;->b:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p0, LO0/i;

    .line 96
    .line 97
    invoke-static {p2, p0, v0, p1}, Lcb/d1;->b(ILO0/i;Loi/a;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
