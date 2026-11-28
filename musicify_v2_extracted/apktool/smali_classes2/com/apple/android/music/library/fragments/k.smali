.class public final Lcom/apple/android/music/library/fragments/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:Leightbitlab/com/blurview/BlurTarget;

.field public final synthetic b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Leightbitlab/com/blurview/BlurTarget;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/k;->a:Leightbitlab/com/blurview/BlurTarget;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/k;->b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 7
    .line 8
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
    sget-object p2, LRb/n;->a:Lz0/E1;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/k;->a:Leightbitlab/com/blurview/BlurTarget;

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    new-instance v0, Lcb/w;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/k;->b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-direct {v0, p0, v1}, Lcb/w;-><init>(Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    const v1, -0x5349e38a

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-static {v1, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/16 v1, 0x38

    .line 50
    .line 51
    invoke-static {p2, v0, p1, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    sget-object p2, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 55
    .line 56
    const v0, 0x20be9410

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 71
    .line 72
    if-nez v0, :cond_2

    .line 73
    .line 74
    if-ne v1, v2, :cond_3

    .line 75
    .line 76
    :cond_2
    new-instance v1, LGj/l;

    .line 77
    .line 78
    const/4 v0, 0x6

    .line 79
    invoke-direct {v1, p0, v0}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    check-cast v1, Loi/l;

    .line 86
    .line 87
    invoke-interface {p1}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    const v0, 0x20beaa07

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-nez v0, :cond_4

    .line 105
    .line 106
    if-ne v3, v2, :cond_5

    .line 107
    .line 108
    :cond_4
    new-instance v3, LU5/V;

    .line 109
    .line 110
    const/4 v0, 0x6

    .line 111
    invoke-direct {v3, p0, v0}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_5
    check-cast v3, Loi/l;

    .line 118
    .line 119
    invoke-interface {p1}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    const/16 p0, 0x180

    .line 123
    .line 124
    invoke-virtual {p2, v1, v3, p1, p0}, Lcom/apple/android/music/library/fragments/h;->b(Loi/l;Loi/l;Lz0/n;I)V

    .line 125
    .line 126
    .line 127
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
