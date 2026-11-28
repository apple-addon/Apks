.class public final synthetic LS/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LS/P0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/P0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LS/P0;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LS/P0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LF/a;

    .line 7
    .line 8
    const-string v0, "_tmpMap"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LS/P0;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, LU5/S;

    .line 16
    .line 17
    iget-object p0, p0, LS/P0;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Lo5/a;

    .line 20
    .line 21
    invoke-virtual {v0, p0, p1}, LU5/S;->D(Lo5/a;LF/a;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object v0, p0, LS/P0;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Loi/l;

    .line 36
    .line 37
    iget-object p0, p0, LS/P0;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 40
    .line 41
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->b(Loi/l;Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Z)Lkotlin/Unit;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_1
    check-cast p1, Lm1/y0$a;

    .line 47
    .line 48
    iget-object v0, p0, LS/P0;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, LS/Q0;

    .line 51
    .line 52
    iget-boolean v1, v0, LS/Q0;->U:Z

    .line 53
    .line 54
    iget-object p0, p0, LS/P0;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p0, Lm1/y0;

    .line 57
    .line 58
    if-eqz v1, :cond_0

    .line 59
    .line 60
    iget v1, v0, LS/Q0;->L:F

    .line 61
    .line 62
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iget v0, v0, LS/Q0;->M:F

    .line 67
    .line 68
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-static {p1, p0, v1, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    iget v1, v0, LS/Q0;->L:F

    .line 77
    .line 78
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    iget v0, v0, LS/Q0;->M:F

    .line 83
    .line 84
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-virtual {p1, p0, v1, v0, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 90
    .line 91
    .line 92
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
