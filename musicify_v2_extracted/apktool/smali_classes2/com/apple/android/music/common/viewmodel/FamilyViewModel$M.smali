.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->fetchSharedPaymentDetails(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$2$1"
    f = "FamilyViewModel.kt"
    l = {
        0x121,
        0x127,
        0x120
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:J

.field public final synthetic f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

.field public final synthetic g:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->e:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->g:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->g:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-wide v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->e:J

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;-><init>(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->b:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, LQj/h;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    move-object v12, p0

    .line 38
    goto :goto_3

    .line 39
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->a:LQj/h;

    .line 40
    .line 41
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v4, LQj/h;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object v12, p0

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v1, p1

    .line 56
    check-cast v1, LQj/h;

    .line 57
    .line 58
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->d:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v7, :cond_6

    .line 61
    .line 62
    sget-object v6, LFb/v;->a:LFb/v;

    .line 63
    .line 64
    sget-object p1, LQb/a;->a:LQb/a;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static {}, LQb/a;->j()Z

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 74
    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    move-object v11, p1

    .line 82
    goto :goto_0

    .line 83
    :cond_4
    move-object v11, v5

    .line 84
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->a:LQj/h;

    .line 87
    .line 88
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->b:I

    .line 89
    .line 90
    iget-wide v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->e:J

    .line 91
    .line 92
    move-object v12, p0

    .line 93
    invoke-virtual/range {v6 .. v12}, LFb/v;->n(Ljava/lang/String;JZLjava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v0, :cond_5

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 101
    .line 102
    if-nez p1, :cond_8

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_6
    move-object v12, p0

    .line 106
    :goto_2
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    iget-object p0, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->g:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 110
    .line 111
    invoke-static {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    new-instance p1, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 116
    .line 117
    invoke-direct {p1}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 118
    .line 119
    .line 120
    iput-object v1, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 121
    .line 122
    iput-object v5, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->a:LQj/h;

    .line 123
    .line 124
    iput v3, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->b:I

    .line 125
    .line 126
    invoke-interface {p0, p1, v12}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-ne p0, v0, :cond_7

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_7
    :goto_3
    move-object p1, v5

    .line 134
    :cond_8
    iput-object v5, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->c:Ljava/lang/Object;

    .line 135
    .line 136
    iput-object v5, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->a:LQj/h;

    .line 137
    .line 138
    iput v2, v12, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;->b:I

    .line 139
    .line 140
    invoke-interface {v1, p1, v12}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    if-ne p0, v0, :cond_9

    .line 145
    .line 146
    :goto_4
    return-object v0

    .line 147
    :cond_9
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0
.end method
