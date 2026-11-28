.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;
.super Lb9/x;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;",
        "Lb9/x;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public k:Ljava/lang/Long;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/x;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A1()I
    .locals 0

    .line 1
    const p0, 0x7f1407ae

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final C1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getViewLifecycleOwner(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment$a;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x3

    .line 21
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final z1()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;->k:Ljava/lang/Long;

    .line 8
    .line 9
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->parentalConsentTermsVersion:Ljava/lang/Long;

    .line 10
    .line 11
    :cond_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const v3, 0x7f0a03c6

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/16 v7, 0xe

    .line 22
    .line 23
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
