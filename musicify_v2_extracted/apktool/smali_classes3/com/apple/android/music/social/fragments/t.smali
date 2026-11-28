.class public final Lcom/apple/android/music/social/fragments/t;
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
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialUpsellFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/SocialUpsellFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/t;->a:Lcom/apple/android/music/social/fragments/SocialUpsellFragment;

    .line 5
    .line 6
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
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/t;->a:Lcom/apple/android/music/social/fragments/SocialUpsellFragment;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/SocialUpsellFragment;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    move-object v0, p1

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object v0, p2

    .line 40
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/SocialUpsellFragment;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    :cond_3
    move-object v1, p2

    .line 49
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/SocialUpsellFragment;->b:Lz0/C0;

    .line 50
    .line 51
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    move-object v2, p1

    .line 56
    check-cast v2, Ljava/lang/String;

    .line 57
    .line 58
    const p1, 0x2ff845da

    .line 59
    .line 60
    .line 61
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v5, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-nez p1, :cond_4

    .line 75
    .line 76
    if-ne p2, v3, :cond_5

    .line 77
    .line 78
    :cond_4
    new-instance p2, LBa/M;

    .line 79
    .line 80
    const/4 p1, 0x7

    .line 81
    invoke-direct {p2, p0, p1}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_5
    check-cast p2, Loi/a;

    .line 88
    .line 89
    invoke-interface {v5}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    const p1, 0x2ff84e8a

    .line 93
    .line 94
    .line 95
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v5, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    if-nez p1, :cond_6

    .line 107
    .line 108
    if-ne v4, v3, :cond_7

    .line 109
    .line 110
    :cond_6
    new-instance v4, LBa/N;

    .line 111
    .line 112
    const/4 p1, 0x6

    .line 113
    invoke-direct {v4, p0, p1}, LBa/N;-><init>(Ljava/lang/Object;I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v5, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_7
    check-cast v4, Loi/a;

    .line 120
    .line 121
    invoke-interface {v5}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    const/4 v6, 0x0

    .line 125
    move-object v3, p2

    .line 126
    invoke-static/range {v0 .. v6}, Lcb/l1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    .line 127
    .line 128
    .line 129
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method
