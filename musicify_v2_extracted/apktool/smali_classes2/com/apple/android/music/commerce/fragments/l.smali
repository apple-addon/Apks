.class public final synthetic Lcom/apple/android/music/commerce/fragments/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/p;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/l;->a:Lcom/apple/android/music/commerce/fragments/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/utils/StoreListener$a;

    .line 2
    .line 3
    const-string v0, "signinEvent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/l;->a:Lcom/apple/android/music/commerce/fragments/p;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/p;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/utils/StoreListener$a;->SIGN_IN_CANCELLED:Lcom/apple/android/music/utils/StoreListener$a;

    .line 16
    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
