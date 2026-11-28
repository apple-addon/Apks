.class public final synthetic La9/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, La9/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La9/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, La9/j;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, La9/j;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, La9/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, La9/j;->d:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LNj/G;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 11
    .line 12
    iget-object v1, p0, La9/j;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 15
    .line 16
    iget-object p0, p0, La9/j;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Loi/p;

    .line 19
    .line 20
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->a(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;Loi/p;LNj/G;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, LU/E;

    .line 26
    .line 27
    const-string v0, "$this$LazyColumn"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, LS/Z;

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    invoke-direct {v0, v1}, LS/Z;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, La9/j;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    new-instance v3, Lcb/d1$c;

    .line 47
    .line 48
    invoke-direct {v3, v0, v1}, Lcb/d1$c;-><init>(LS/Z;Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcb/d1$d;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcb/d1$d;-><init>(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    new-instance v4, Lcb/d1$e;

    .line 57
    .line 58
    iget-object v5, p0, La9/j;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v5, Ljava/util/Set;

    .line 61
    .line 62
    iget-object p0, p0, La9/j;->d:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Loi/l;

    .line 65
    .line 66
    invoke-direct {v4, v1, v5, p0}, Lcb/d1$e;-><init>(Ljava/util/List;Ljava/util/Set;Loi/l;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, LH0/h;

    .line 70
    .line 71
    const v1, 0x2fd4df92

    .line 72
    .line 73
    .line 74
    const/4 v5, 0x1

    .line 75
    invoke-direct {p0, v1, v4, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p1, v2, v3, v0, p0}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    :pswitch_1
    check-cast p1, LU/E;

    .line 85
    .line 86
    const-string v0, "$this$LazyColumn"

    .line 87
    .line 88
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, La9/l;

    .line 92
    .line 93
    iget-object v1, p0, La9/j;->c:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v1, LH0/h;

    .line 96
    .line 97
    iget-object v2, p0, La9/j;->d:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v2, La9/i;

    .line 100
    .line 101
    iget-object p0, p0, La9/j;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, Ljava/lang/String;

    .line 104
    .line 105
    invoke-direct {v0, p0, v1, v2}, La9/l;-><init>(Ljava/lang/String;LH0/h;La9/i;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, LH0/h;

    .line 109
    .line 110
    const v1, 0x1a790525

    .line 111
    .line 112
    .line 113
    const/4 v2, 0x1

    .line 114
    invoke-direct {p0, v1, v0, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 115
    .line 116
    .line 117
    const/4 v0, 0x3

    .line 118
    const/4 v1, 0x0

    .line 119
    invoke-static {p1, v1, p0, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
