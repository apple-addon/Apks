.class public final synthetic Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$b;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lcom/apple/android/music/icloud2/model/a$b;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/icloud2/model/a$b;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 11
    .line 12
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->e:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getState()LQj/x0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 27
    .line 28
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->y1(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;)Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    sget p0, Lb9/L;->a:F

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->a:Ljava/util/List;

    .line 39
    .line 40
    check-cast p0, Ljava/lang/Iterable;

    .line 41
    .line 42
    new-instance v0, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    instance-of v4, v2, Lcom/apple/android/music/icloud2/model/a$b;

    .line 62
    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Lcom/apple/android/music/icloud2/model/a$b;

    .line 91
    .line 92
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/a$b;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget-object v2, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->CHILD:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 99
    .line 100
    if-ne v0, v2, :cond_3

    .line 101
    .line 102
    const/4 p0, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 105
    :goto_2
    const-string v0, "intent_key_family_has_u13"

    .line 106
    .line 107
    invoke-virtual {v3, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 108
    .line 109
    .line 110
    const-string p0, "key_family_member_details"

    .line 111
    .line 112
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/a$b;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 113
    .line 114
    invoke-virtual {v3, p0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    const v2, 0x7f0a03ce

    .line 120
    .line 121
    .line 122
    const/16 v6, 0xc

    .line 123
    .line 124
    const/4 v4, 0x0

    .line 125
    const/4 v5, 0x0

    .line 126
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 127
    .line 128
    .line 129
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method
