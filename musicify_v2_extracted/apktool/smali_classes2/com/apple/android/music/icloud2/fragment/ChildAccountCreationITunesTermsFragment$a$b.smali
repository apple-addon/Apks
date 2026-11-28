.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment$a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment$a$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;->getTosObjects()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;->getContent()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, p2

    .line 26
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment$a$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment;

    .line 27
    .line 28
    iget-object v1, p0, Lb9/x;->e:Lz0/C0;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;->getAcceptDialogString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v0, p2

    .line 41
    :goto_1
    iget-object v1, p0, Lb9/x;->f:Lz0/C0;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;->getTosObjects()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;->getVersion()Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    move-object v0, p2

    .line 68
    :goto_2
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationITunesTermsFragment;->k:Ljava/lang/Long;

    .line 69
    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;->getVersions()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    :cond_3
    iget-object p0, p0, Lb9/x;->g:Lz0/C0;

    .line 77
    .line 78
    invoke-virtual {p0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
