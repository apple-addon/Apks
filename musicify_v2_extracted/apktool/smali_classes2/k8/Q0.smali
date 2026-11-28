.class public final synthetic Lk8/Q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lj8/C;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lj8/C;

.field public final synthetic d:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

.field public final synthetic e:LSb/B3;

.field public final synthetic f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

.field public final synthetic g:LN8/q;

.field public final synthetic h:F


# direct methods
.method public synthetic constructor <init>(Lj8/C;Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;LSb/B3;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;LN8/q;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/Q0;->a:Lj8/C;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/Q0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/Q0;->c:Lj8/C;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/Q0;->d:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/Q0;->e:LSb/B3;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/Q0;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/Q0;->g:LN8/q;

    .line 17
    .line 18
    iput p8, p0, Lk8/Q0;->h:F

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x3

    .line 10
    iget-object v2, p0, Lk8/Q0;->a:Lj8/C;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    new-instance v4, LSb/m2;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    invoke-direct {v4, v2, v5}, LSb/m2;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    new-instance v2, LH0/h;

    .line 22
    .line 23
    const v5, 0x1bd6d86e

    .line 24
    .line 25
    .line 26
    invoke-direct {v2, v5, v4, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0, v2, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    new-instance v2, Lk8/S0;

    .line 33
    .line 34
    iget-object v4, p0, Lk8/Q0;->d:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 35
    .line 36
    iget-object v7, p0, Lk8/Q0;->b:Loi/l;

    .line 37
    .line 38
    iget-object v5, p0, Lk8/Q0;->c:Lj8/C;

    .line 39
    .line 40
    invoke-direct {v2, v4, v5, v7}, Lk8/S0;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lj8/C;Loi/l;)V

    .line 41
    .line 42
    .line 43
    new-instance v4, LH0/h;

    .line 44
    .line 45
    const v5, -0x7ced39ad

    .line 46
    .line 47
    .line 48
    invoke-direct {v4, v5, v2, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1, v0, v4, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 52
    .line 53
    .line 54
    new-instance v5, Lk8/T0;

    .line 55
    .line 56
    iget-object v8, p0, Lk8/Q0;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 57
    .line 58
    iget-object v9, p0, Lk8/Q0;->g:LN8/q;

    .line 59
    .line 60
    iget v10, p0, Lk8/Q0;->h:F

    .line 61
    .line 62
    iget-object v6, p0, Lk8/Q0;->e:LSb/B3;

    .line 63
    .line 64
    invoke-direct/range {v5 .. v10}, Lk8/T0;-><init>(LSb/B3;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;LN8/q;F)V

    .line 65
    .line 66
    .line 67
    new-instance p0, LH0/h;

    .line 68
    .line 69
    const v2, 0x192bdd4a

    .line 70
    .line 71
    .line 72
    invoke-direct {p0, v2, v5, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1, v0, p0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
