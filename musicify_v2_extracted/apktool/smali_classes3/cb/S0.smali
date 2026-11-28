.class public final synthetic Lcb/S0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/c;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/viewmodel/c;Ljava/lang/String;Loi/l;Loi/p;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/S0;->a:Lcom/apple/android/music/social/viewmodel/c;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/S0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/S0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/S0;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/S0;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    const-string v0, "$this$LazyColumn"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcb/Y0$b;

    .line 9
    .line 10
    iget-object v1, p0, Lcb/S0;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lcb/Y0$b;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LH0/h;

    .line 16
    .line 17
    const v2, -0x2e6acdaa

    .line 18
    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    const-string v2, "room_title"

    .line 26
    .line 27
    invoke-static {p1, v2, v1, v0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 28
    .line 29
    .line 30
    iget-object v6, p0, Lcb/S0;->a:Lcom/apple/android/music/social/viewmodel/c;

    .line 31
    .line 32
    move-object v0, v6

    .line 33
    check-cast v0, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 34
    .line 35
    iget-object v5, v0, Lcom/apple/android/music/social/viewmodel/c$e;->a:Ljava/util/List;

    .line 36
    .line 37
    new-instance v0, Lcb/W0;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    new-instance v2, Lcb/Y0$i;

    .line 47
    .line 48
    invoke-direct {v2, v0, v5}, Lcb/Y0$i;-><init>(Lcb/W0;Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcb/Y0$j;

    .line 52
    .line 53
    invoke-direct {v0, v5}, Lcb/Y0$j;-><init>(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    new-instance v4, Lcb/Y0$k;

    .line 57
    .line 58
    iget-object v8, p0, Lcb/S0;->d:Loi/p;

    .line 59
    .line 60
    iget-object v9, p0, Lcb/S0;->e:Loi/l;

    .line 61
    .line 62
    iget-object v7, p0, Lcb/S0;->c:Loi/l;

    .line 63
    .line 64
    invoke-direct/range {v4 .. v9}, Lcb/Y0$k;-><init>(Ljava/util/List;Lcom/apple/android/music/social/viewmodel/c;Loi/l;Loi/p;Loi/l;)V

    .line 65
    .line 66
    .line 67
    new-instance p0, LH0/h;

    .line 68
    .line 69
    const v5, 0x799532c4

    .line 70
    .line 71
    .line 72
    invoke-direct {p0, v5, v4, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v1, v2, v0, p0}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
