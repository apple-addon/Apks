.class public final synthetic LO/T0;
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
.method public synthetic constructor <init>(Ljava/util/List;Lja/E0;LO0/i;I)V
    .locals 0

    .line 1
    const/4 p4, 0x1

    iput p4, p0, LO/T0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/T0;->b:Ljava/lang/Object;

    iput-object p2, p0, LO/T0;->c:Ljava/lang/Object;

    iput-object p3, p0, LO/T0;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/C;LO/m1;LO/B0;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LO/T0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/T0;->b:Ljava/lang/Object;

    iput-object p2, p0, LO/T0;->c:Ljava/lang/Object;

    iput-object p3, p0, LO/T0;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LO/T0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    iget-object v0, p0, LO/T0;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lja/E0;

    .line 21
    .line 22
    iget-object v1, p0, LO/T0;->d:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, LO0/i;

    .line 25
    .line 26
    iget-object p0, p0, LO/T0;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Ljava/util/List;

    .line 29
    .line 30
    invoke-static {p0, v0, v1, p1, p2}, Lmc/L;->b(Ljava/util/List;Lja/E0;LO0/i;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    check-cast p2, Ljava/lang/Float;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    iget-object p2, p0, LO/T0;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p2, Lkotlin/jvm/internal/C;

    .line 50
    .line 51
    iget v0, p2, Lkotlin/jvm/internal/C;->a:F

    .line 52
    .line 53
    sub-float/2addr p1, v0

    .line 54
    iget-object v0, p0, LO/T0;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, LO/m1;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, LO/m1;->d(F)F

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p1}, LO/m1;->h(F)J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    iget-object p0, p0, LO/T0;->d:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, LO/B0;

    .line 69
    .line 70
    invoke-interface {p0, v1, v2}, LO/B0;->a(J)J

    .line 71
    .line 72
    .line 73
    move-result-wide p0

    .line 74
    invoke-virtual {v0, p0, p1}, LO/m1;->g(J)F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-virtual {v0, p0}, LO/m1;->d(F)F

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    iget p1, p2, Lkotlin/jvm/internal/C;->a:F

    .line 83
    .line 84
    add-float/2addr p1, p0

    .line 85
    iput p1, p2, Lkotlin/jvm/internal/C;->a:F

    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
