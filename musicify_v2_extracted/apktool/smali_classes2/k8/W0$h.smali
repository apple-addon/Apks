.class public final Lk8/W0$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/W0;->a(Lj8/c;ZFLoi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

.field public final synthetic c:LN8/q;

.field public final synthetic d:LT0/o;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;LN8/q;LT0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/W0$h;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/W0$h;->b:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/W0$h;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/W0$h;->d:LT0/o;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    iget-object p2, p0, Lk8/W0$h;->a:Ljava/lang/String;

    .line 26
    .line 27
    if-nez p2, :cond_2

    .line 28
    .line 29
    const-string p2, ""

    .line 30
    .line 31
    :cond_2
    const v0, -0x718db280

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lk8/W0$h;->c:LN8/q;

    .line 38
    .line 39
    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iget-object v2, p0, Lk8/W0$h;->d:LT0/o;

    .line 44
    .line 45
    invoke-interface {p1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    or-int/2addr v1, v3

    .line 50
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-ne v3, v1, :cond_4

    .line 59
    .line 60
    :cond_3
    new-instance v3, LS/u1;

    .line 61
    .line 62
    const/4 v1, 0x3

    .line 63
    invoke-direct {v3, v0, v1, v2}, LS/u1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    check-cast v3, Loi/l;

    .line 70
    .line 71
    invoke-interface {p1}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, Lk8/W0$h;->b:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-static {p2, p0, v3, p1, v0}, Lk8/W0;->b(Ljava/lang/String;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;Loi/l;Lz0/n;I)V

    .line 78
    .line 79
    .line 80
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
