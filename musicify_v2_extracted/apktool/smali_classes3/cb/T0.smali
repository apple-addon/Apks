.class public final synthetic Lcb/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/c;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/q;

.field public final synthetic d:Loi/p;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/viewmodel/c;Ljava/lang/String;Loi/q;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/T0;->a:Lcom/apple/android/music/social/viewmodel/c;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/T0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/T0;->c:Loi/q;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/T0;->d:Loi/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LV/M;

    .line 3
    .line 4
    const-string p1, "$this$LazyVerticalGrid"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LX/c;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {p1, v1}, LX/c;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcb/Y0$f;

    .line 16
    .line 17
    iget-object v2, p0, Lcb/T0;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v1, v2}, Lcb/Y0$f;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LH0/h;

    .line 23
    .line 24
    const v3, 0x5fd89b00

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    invoke-direct {v2, v3, v1, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    const-string v3, "room_title"

    .line 33
    .line 34
    invoke-static {v0, v3, p1, v2, v1}, LV/M;->c(LV/M;Ljava/lang/String;Loi/l;LH0/h;I)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcb/T0;->a:Lcom/apple/android/music/social/viewmodel/c;

    .line 38
    .line 39
    move-object v1, p1

    .line 40
    check-cast v1, Lcom/apple/android/music/social/viewmodel/c$a;

    .line 41
    .line 42
    iget-object v1, v1, Lcom/apple/android/music/social/viewmodel/c$a;->a:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    new-instance v2, Lcb/Y0$g;

    .line 49
    .line 50
    iget-object v3, p0, Lcb/T0;->c:Loi/q;

    .line 51
    .line 52
    iget-object p0, p0, Lcb/T0;->d:Loi/p;

    .line 53
    .line 54
    invoke-direct {v2, p1, v3, p0}, Lcb/Y0$g;-><init>(Lcom/apple/android/music/social/viewmodel/c;Loi/q;Loi/p;)V

    .line 55
    .line 56
    .line 57
    new-instance v5, LH0/h;

    .line 58
    .line 59
    const p0, -0x16989d9    # -9.999884E37f

    .line 60
    .line 61
    .line 62
    invoke-direct {v5, p0, v2, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 63
    .line 64
    .line 65
    sget-object v4, LV/L;->a:LV/L;

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    const/4 v3, 0x0

    .line 69
    invoke-interface/range {v0 .. v5}, LV/M;->h(ILoi/l;Loi/p;Loi/l;LH0/h;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0
.end method
