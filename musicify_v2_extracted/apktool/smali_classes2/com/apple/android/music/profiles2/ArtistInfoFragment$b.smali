.class public final Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistInfoFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lla/U0;

.field public final synthetic b:Lla/a;

.field public final synthetic c:Lcom/apple/android/music/profiles2/ArtistInfoFragment;


# direct methods
.method public constructor <init>(Lla/U0;Lla/a;Lcom/apple/android/music/profiles2/ArtistInfoFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;->a:Lla/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;->b:Lla/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;->c:Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p1, 0x58a3bc40

    .line 27
    .line 28
    .line 29
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;->c:Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 33
    .line 34
    invoke-interface {v5, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 43
    .line 44
    if-nez p2, :cond_2

    .line 45
    .line 46
    if-ne v0, v1, :cond_3

    .line 47
    .line 48
    :cond_2
    new-instance v0, LCk/d0;

    .line 49
    .line 50
    const/4 p2, 0x7

    .line 51
    invoke-direct {v0, p1, p2}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    move-object v3, v0

    .line 58
    check-cast v3, Loi/a;

    .line 59
    .line 60
    invoke-interface {v5}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    const p2, 0x58a3c74c

    .line 64
    .line 65
    .line 66
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v5, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-nez p2, :cond_4

    .line 78
    .line 79
    if-ne v0, v1, :cond_5

    .line 80
    .line 81
    :cond_4
    new-instance v0, LCk/e0;

    .line 82
    .line 83
    const/16 p2, 0xb

    .line 84
    .line 85
    invoke-direct {v0, p1, p2}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    move-object v4, v0

    .line 92
    check-cast v4, Loi/a;

    .line 93
    .line 94
    invoke-interface {v5}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;->a:Lla/U0;

    .line 98
    .line 99
    const/16 v6, 0x180

    .line 100
    .line 101
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment$b;->b:Lla/a;

    .line 102
    .line 103
    const/4 v2, 0x1

    .line 104
    invoke-static/range {v0 .. v6}, Lla/n1;->d(Lla/U0;Lla/a;ZLoi/a;Loi/a;Lz0/n;I)V

    .line 105
    .line 106
    .line 107
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0
.end method
