.class public final synthetic Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$b;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 5
    .line 6
    sget v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->f:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->validate()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->applyTo(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v4, 0x0

    .line 34
    const/16 v7, 0xe

    .line 35
    .line 36
    const v3, 0x7f0a03c4

    .line 37
    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    const v2, 0x7f1404db

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    sget-object v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$d;->a:[I

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    aget v1, v3, v1

    .line 59
    .line 60
    if-eq v1, v0, :cond_2

    .line 61
    .line 62
    const/4 v3, 0x2

    .line 63
    if-eq v1, v3, :cond_2

    .line 64
    .line 65
    const/4 v3, 0x3

    .line 66
    if-ne v1, v3, :cond_1

    .line 67
    .line 68
    const v1, 0x7f1404da

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    new-instance p0, Lai/n;

    .line 73
    .line 74
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_2
    const v1, 0x7f1404dc

    .line 79
    .line 80
    .line 81
    :goto_0
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v3, LBa/k0;

    .line 86
    .line 87
    invoke-direct {v3, v0}, LBa/k0;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v2, v1, v3}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
