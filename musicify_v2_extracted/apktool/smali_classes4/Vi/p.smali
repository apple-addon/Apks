.class public final LVi/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LVi/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LVi/p;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ldj/c;

    .line 7
    .line 8
    const-string v0, "fqName"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LVi/p;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lqj/b;

    .line 16
    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, LDi/x;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lqj/b;->b:LJi/g;

    .line 24
    .line 25
    sget-object v2, LBi/s;->k:Ldj/f;

    .line 26
    .line 27
    invoke-virtual {p1, v2}, Ldj/c;->c(Ldj/f;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x0

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    move-object v1, v3

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object v2, Lrj/a;->m:Lrj/a;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Lrj/a;->a(Ldj/c;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v1, v1, LJi/g;->b:Lrj/d;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, Lrj/d;->a(Ljava/lang/String;)Ljava/io/InputStream;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :goto_0
    if-eqz v1, :cond_1

    .line 55
    .line 56
    iget-object v2, v0, Lqj/b;->a:Ltj/c;

    .line 57
    .line 58
    iget-object v0, v0, Lqj/b;->c:LHi/N;

    .line 59
    .line 60
    invoke-static {p1, v2, v0, v1}, Lrj/c$a;->a(Ldj/c;Ltj/c;LEi/D;Ljava/io/InputStream;)Lrj/c;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object p1, v3

    .line 66
    :goto_1
    if-eqz p1, :cond_3

    .line 67
    .line 68
    iget-object p0, p0, Lqj/b;->d:Lqj/l;

    .line 69
    .line 70
    if-eqz p0, :cond_2

    .line 71
    .line 72
    invoke-virtual {p1, p0}, Lqj/p;->N0(Lqj/l;)V

    .line 73
    .line 74
    .line 75
    move-object v3, p1

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    const-string p0, "components"

    .line 78
    .line 79
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v3

    .line 83
    :cond_3
    :goto_2
    return-object v3

    .line 84
    :pswitch_0
    check-cast p1, LVi/Z$a$a;

    .line 85
    .line 86
    const-string v0, "$this$function"

    .line 87
    .line 88
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 92
    .line 93
    filled-new-array {v0}, [LVi/h;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget-object p0, p0, LVi/p;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p0, Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
