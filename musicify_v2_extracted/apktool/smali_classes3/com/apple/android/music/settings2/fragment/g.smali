.class public final Lcom/apple/android/music/settings2/fragment/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSa/d0;

.field public final synthetic b:LSb/w;


# direct methods
.method public constructor <init>(LSa/d0;LSb/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/g;->a:LSa/d0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/g;->b:LSb/w;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, LU/d;

    .line 3
    .line 4
    check-cast p2, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const-string v1, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p3, 0x11

    .line 18
    .line 19
    const/16 p3, 0x10

    .line 20
    .line 21
    if-ne p1, p3, :cond_1

    .line 22
    .line 23
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 35
    invoke-static {p2, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->g(Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    iget-object p3, p0, Lcom/apple/android/music/settings2/fragment/g;->a:LSa/d0;

    .line 39
    .line 40
    iget-object v1, p3, LSa/d0;->f:Ljava/lang/String;

    .line 41
    .line 42
    const v2, -0x20874119

    .line 43
    .line 44
    .line 45
    invoke-interface {p2, v2}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-static {v1, p2, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->f(Ljava/lang/String;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p3, LSa/d0;->g:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Collection;

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    new-instance p1, LVb/t0;

    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/g;->b:LSb/w;

    .line 72
    .line 73
    invoke-direct {p1, p3, v0, p0}, LVb/t0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const p0, 0x1b4cedfe

    .line 77
    .line 78
    .line 79
    invoke-static {p0, v0, p1, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    const/4 p1, 0x6

    .line 84
    invoke-static {p0, p2, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->b(LH0/h;Lz0/n;I)V

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method
