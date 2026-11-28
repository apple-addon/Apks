.class public final Lb9/G$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/G$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/G$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lb9/G$a$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb9/G$a$a$a;

    .line 7
    .line 8
    iget v1, v0, Lb9/G$a$a$a;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb9/G$a$a$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb9/G$a$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb9/G$a$a$a;-><init>(Lb9/G$a$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb9/G$a$a$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb9/G$a$a$a;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, Lb9/G$a$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 52
    .line 53
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget p2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->e:I

    .line 61
    .line 62
    iget-object p0, p0, Lb9/G$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iput-object p0, v0, Lb9/G$a$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 73
    .line 74
    iput v4, v0, Lb9/G$a$a$a;->d:I

    .line 75
    .line 76
    invoke-virtual {p2, v2, p1, v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->onFamilyMemberDetails(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-ne p2, v1, :cond_4

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    check-cast p2, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;

    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    iput-object p1, v0, Lb9/G$a$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 87
    .line 88
    iput v3, v0, Lb9/G$a$a$a;->d:I

    .line 89
    .line 90
    invoke-static {p0, p2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->x1(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$b;Lgi/c;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-ne p0, v1, :cond_5

    .line 95
    .line 96
    :goto_2
    return-object v1

    .line 97
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lb9/G$a$a;->c(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
