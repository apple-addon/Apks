.class public final Lb9/r$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/r$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;->getSuccess()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iget-object p0, p0, Lb9/r$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v2, 0x0

    .line 26
    const/16 v5, 0xe

    .line 27
    .line 28
    const v1, 0x7f0a03c9

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const p1, 0x7f1404e6

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const p2, 0x7f1404e5

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    new-instance v0, LBa/k0;

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    invoke-direct {v0, v1}, LBa/k0;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1, p2, v0}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
