.class public final synthetic Lp0/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Z

.field public final synthetic c:LV0/O;

.field public final synthetic d:LV0/r;


# direct methods
.method public synthetic constructor <init>(Loi/a;ZLV0/O;LV0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/d;->a:Loi/a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lp0/d;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lp0/d;->c:LV0/O;

    .line 9
    .line 10
    iput-object p4, p0, Lp0/d;->d:LV0/r;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/c;

    .line 3
    .line 4
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lp0/d;->a:Loi/a;

    .line 8
    .line 9
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object v1, p0, Lp0/d;->c:LV0/O;

    .line 25
    .line 26
    iget-object v5, p0, Lp0/d;->d:LV0/r;

    .line 27
    .line 28
    iget-boolean p0, p0, Lp0/d;->b:Z

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, LX0/e;->t()J

    .line 33
    .line 34
    .line 35
    move-result-wide p0

    .line 36
    invoke-interface {v0}, LX0/e;->E1()LX0/a$b;

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    invoke-virtual {v8}, LX0/a$b;->d()J

    .line 41
    .line 42
    .line 43
    move-result-wide v9

    .line 44
    invoke-virtual {v8}, LX0/a$b;->a()LV0/x;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2}, LV0/x;->save()V

    .line 49
    .line 50
    .line 51
    :try_start_0
    iget-object v2, v8, LX0/a$b;->a:LX0/b;

    .line 52
    .line 53
    const/high16 v3, -0x40800000    # -1.0f

    .line 54
    .line 55
    const/high16 v4, 0x3f800000    # 1.0f

    .line 56
    .line 57
    invoke-virtual {v2, v3, v4, p0, p1}, LX0/b;->b(FFJ)V

    .line 58
    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    const/16 v7, 0x2e

    .line 62
    .line 63
    const-wide/16 v2, 0x0

    .line 64
    .line 65
    const/4 v4, 0x0

    .line 66
    invoke-static/range {v0 .. v7}, LX0/e;->U0(LX0/e;LV0/O;JFLV0/z;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    invoke-static {v8, v9, v10}, LH/a;->i(LX0/a$b;J)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    move-object p0, v0

    .line 75
    invoke-static {v8, v9, v10}, LH/a;->i(LX0/a$b;J)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_1
    const/4 v4, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    const-wide/16 v2, 0x0

    .line 82
    .line 83
    const/16 v7, 0x2e

    .line 84
    .line 85
    invoke-static/range {v0 .. v7}, LX0/e;->U0(LX0/e;LV0/O;JFLV0/z;II)V

    .line 86
    .line 87
    .line 88
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
