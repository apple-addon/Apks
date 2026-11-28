.class public final synthetic LU5/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LU5/o;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LU5/o;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, LU5/o;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LU5/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p1, p0, LU5/o;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lmc/h;

    .line 11
    .line 12
    iget-object p1, p1, Lmc/h;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 13
    .line 14
    iget p0, p0, LU5/o;->b:I

    .line 15
    .line 16
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_0
    iget-object v0, p0, LU5/o;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    iget p0, p0, LU5/o;->b:I

    .line 31
    .line 32
    check-cast p1, Lo5/a;

    .line 33
    .line 34
    const-string v1, "_connection"

    .line 35
    .line 36
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?"

    .line 40
    .line 41
    invoke-interface {p1, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v1, 0x1

    .line 46
    :try_start_0
    invoke-interface {p1, v1, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x2

    .line 50
    int-to-long v1, p0

    .line 51
    invoke-interface {p1, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 52
    .line 53
    .line 54
    const-string p0, "work_spec_id"

    .line 55
    .line 56
    invoke-static {p1, p0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    const-string v0, "generation"

    .line 61
    .line 62
    invoke-static {p1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    const-string v1, "system_id"

    .line 67
    .line 68
    invoke-static {p1, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_0

    .line 77
    .line 78
    invoke-interface {p1, p0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {p1, v0}, Lo5/c;->n0(I)J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    long-to-int v0, v2

    .line 87
    invoke-interface {p1, v1}, Lo5/c;->n0(I)J

    .line 88
    .line 89
    .line 90
    move-result-wide v1

    .line 91
    long-to-int v1, v1

    .line 92
    new-instance v2, LU5/m;

    .line 93
    .line 94
    invoke-direct {v2, p0, v0, v1}, LU5/m;-><init>(Ljava/lang/String;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :catchall_0
    move-exception p0

    .line 99
    goto :goto_1

    .line 100
    :cond_0
    const/4 v2, 0x0

    .line 101
    :goto_0
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 102
    .line 103
    .line 104
    return-object v2

    .line 105
    :goto_1
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
