.class public final Lru/rustore/sdk/core/util/RuStoreUtils;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lru/rustore/sdk/core/util/RuStoreUtils;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/util/RuStoreUtils;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/core/util/RuStoreUtils;->INSTANCE:Lru/rustore/sdk/core/util/RuStoreUtils;

    .line 7
    .line 8
    return-void
.end method

.method public static final access$showOpenAppError(Lru/rustore/sdk/core/util/RuStoreUtils;Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget p0, Lru/rustore/sdk/core/R$string;->default_open_error:I

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p1, p0, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final isRuStoreInstalled(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ru.vk.store.qa"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lru/rustore/sdk/core/util/ContextExtKt;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "ru.vk.store"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lru/rustore/sdk/core/util/ContextExtKt;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1

    .line 25
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 26
    return p1
.end method

.method public final openRuStore(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ru.vk.store.qa"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lru/rustore/sdk/core/util/ContextExtKt;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStore$1$1;

    .line 15
    .line 16
    invoke-direct {v1, p1}, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStore$1$1;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v0, v1}, Lru/rustore/sdk/core/util/ContextExtKt;->openApp(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStore$1$2;

    .line 24
    .line 25
    invoke-direct {v0, p1}, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStore$1$2;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "ru.vk.store"

    .line 29
    .line 30
    invoke-static {p1, v1, v0}, Lru/rustore/sdk/core/util/ContextExtKt;->openApp(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final openRuStoreAuthorization(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "rustore://auth/sdk_flow?packageName="

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreAuthorization$1;

    .line 25
    .line 26
    invoke-direct {v1, p1}, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreAuthorization$1;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0, v1}, Lru/rustore/sdk/core/util/ContextExtKt;->openUrl(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final openRuStoreDownloadInstruction(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreDownloadInstruction$1;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lru/rustore/sdk/core/util/RuStoreUtils$openRuStoreDownloadInstruction$1;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "https://trk.mail.ru/c/fd4xl1"

    .line 12
    .line 13
    invoke-static {p1, v1, v0}, Lru/rustore/sdk/core/util/ContextExtKt;->openUrl(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
