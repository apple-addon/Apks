.class public final Lcom/apple/android/music/settings2/fragment/f;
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


# direct methods
.method public constructor <init>(LSa/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/f;->a:LSa/d0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    const p1, 0x7f14015e

    .line 34
    .line 35
    .line 36
    invoke-static {p2, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const/4 p3, 0x0

    .line 41
    invoke-static {p1, p2, p3}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->f(Ljava/lang/String;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    new-instance p1, Lcom/apple/android/music/settings2/fragment/e;

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/f;->a:LSa/d0;

    .line 47
    .line 48
    invoke-direct {p1, p0}, Lcom/apple/android/music/settings2/fragment/e;-><init>(LSa/d0;)V

    .line 49
    .line 50
    .line 51
    const v0, -0x6093898c

    .line 52
    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    invoke-static {v0, v1, p1, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/4 v0, 0x6

    .line 60
    invoke-static {p1, p2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->b(LH0/h;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, LSa/d0;->e:Ljava/lang/String;

    .line 64
    .line 65
    if-nez p0, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    new-instance p1, Lz1/c;

    .line 69
    .line 70
    invoke-direct {p1, p0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1, p2, p3}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->e(Lz1/c;Lz0/n;I)V

    .line 74
    .line 75
    .line 76
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
