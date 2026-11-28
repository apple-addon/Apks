.class public final Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$a;->a:Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p1, 0x7f140640

    .line 27
    .line 28
    .line 29
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 34
    .line 35
    invoke-interface {v6, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lbc/a;

    .line 40
    .line 41
    iget-wide v3, p1, Lbc/a;->J:J

    .line 42
    .line 43
    const p1, 0xa53f72a

    .line 44
    .line 45
    .line 46
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$a;->a:Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 50
    .line 51
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    if-ne p2, p1, :cond_3

    .line 64
    .line 65
    :cond_2
    new-instance p2, LF7/b;

    .line 66
    .line 67
    const/4 p1, 0x4

    .line 68
    invoke-direct {p2, p0, p1}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v6, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    move-object v1, p2

    .line 75
    check-cast v1, Loi/a;

    .line 76
    .line 77
    invoke-interface {v6}, Lz0/n;->J()V

    .line 78
    .line 79
    .line 80
    const/4 v7, 0x0

    .line 81
    const/16 v8, 0x14

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-static/range {v0 .. v8}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 86
    .line 87
    .line 88
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
