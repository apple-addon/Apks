.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment$a$a;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;

    .line 2
    .line 3
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment$a$a;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;

    .line 6
    .line 7
    iget-object v0, p0, Lb9/x;->h:Lz0/C0;

    .line 8
    .line 9
    invoke-virtual {v0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;->getTosObjects()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;->getContent()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, p2

    .line 35
    :goto_0
    iget-object v1, p0, Lb9/x;->e:Lz0/C0;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;->getTosObjects()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;->getVersion()Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    move-object v0, p2

    .line 62
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;->k:Ljava/lang/Long;

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;->getVersions()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    :cond_2
    iget-object p0, p0, Lb9/x;->g:Lz0/C0;

    .line 71
    .line 72
    invoke-virtual {p0, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method
