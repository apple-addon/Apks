.class public final Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "Lcom/apple/android/music/model/subscription/MusicStatus;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$1"
    f = "AccountSettingsViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Lcom/apple/android/music/model/subscription/MusicStatus;

.field public synthetic b:Ljava/lang/String;

.field public synthetic c:Ljava/lang/String;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/String;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/String;

    .line 6
    .line 7
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-direct {p0, v0, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->b:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->c:Ljava/lang/String;

    .line 20
    .line 21
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->b:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$b$a;->c:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;

    .line 13
    .line 14
    invoke-direct {v1, p1, v0, p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;-><init>(Lcom/apple/android/music/model/subscription/MusicStatus;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method
