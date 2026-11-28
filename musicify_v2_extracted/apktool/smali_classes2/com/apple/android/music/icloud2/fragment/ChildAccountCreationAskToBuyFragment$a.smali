.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->s1(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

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
    goto/16 :goto_6

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget p2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->f:I

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const/4 v0, 0x0

    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    const-string v1, "intent_key_family_invitee_under18"

    .line 38
    .line 39
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    const/4 v1, 0x1

    .line 44
    if-ne p2, v1, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move v1, v0

    .line 48
    :goto_1
    const/4 p2, 0x0

    .line 49
    const-string v2, ""

    .line 50
    .line 51
    if-eqz v1, :cond_5

    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    const-string v1, "intent_key_family_invitee_username"

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    move-object p0, p2

    .line 67
    :goto_2
    if-nez p0, :cond_4

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_4
    move-object v2, p0

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-nez p0, :cond_6

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->shouldSwapNameOrder()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_9

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    .line 94
    .line 95
    if-nez v1, :cond_7

    .line 96
    .line 97
    move-object v1, v2

    .line 98
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    .line 99
    .line 100
    if-nez p0, :cond_8

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_8
    move-object v2, p0

    .line 104
    :goto_3
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    goto :goto_5

    .line 109
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    .line 110
    .line 111
    if-nez v1, :cond_a

    .line 112
    .line 113
    move-object v1, v2

    .line 114
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    .line 115
    .line 116
    if-nez p0, :cond_b

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_b
    move-object v2, p0

    .line 120
    :goto_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v1, " "

    .line 129
    .line 130
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-static {p0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    :goto_5
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    const v1, 0x7f140179

    .line 153
    .line 154
    .line 155
    invoke-static {v1, p0, p1}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-static {v0, p2, p0, p1}, La9/u;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0
.end method
