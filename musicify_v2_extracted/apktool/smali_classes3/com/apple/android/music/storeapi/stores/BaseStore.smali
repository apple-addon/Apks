.class public abstract Lcom/apple/android/music/storeapi/stores/BaseStore;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/stores/BaseStore$StoreApiMigrationException;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0008\u0006\u0008&\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\r\u0010\u000c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\r\u0010\r\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J#\u0010\u0013\u001a\u00020\u00082\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00080\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0003R\u001c\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R,\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00080\u00100\u001a8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/BaseStore;",
        "",
        "<init>",
        "()V",
        "",
        "existsJsonPreferenceFile",
        "()Z",
        "loadJsonPreferenceFile",
        "",
        "saveJsonPreferenceFile",
        "clearJsonPreferenceFile",
        "runMigration",
        "constructStore",
        "reset",
        "save",
        "reload",
        "Lkotlin/Function1;",
        "Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;",
        "callback",
        "setErrorListener",
        "(Loi/l;)V",
        "invokeErrorListeners",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "",
        "errorListeners",
        "Ljava/util/List;",
        "getErrorListeners",
        "()Ljava/util/List;",
        "StoreApiMigrationException",
        "StoreApi_musicRelease"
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
.field private final TAG:Ljava/lang/String;

.field private final errorListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Loi/l<",
            "Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/BaseStore;->TAG:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/BaseStore;->errorListeners:Ljava/util/List;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public abstract clearJsonPreferenceFile()V
.end method

.method public final constructStore()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->existsJsonPreferenceFile()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->reload()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->runMigration()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p0

    .line 19
    new-instance v0, Lcom/apple/android/music/storeapi/stores/BaseStore$StoreApiMigrationException;

    .line 20
    .line 21
    const-string v1, "Migration failed. "

    .line 22
    .line 23
    invoke-direct {v0, v1, p0}, Lcom/apple/android/music/storeapi/stores/BaseStore$StoreApiMigrationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public abstract existsJsonPreferenceFile()Z
.end method

.method public final getErrorListeners()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Loi/l<",
            "Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/BaseStore;->errorListeners:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final invokeErrorListeners()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/BaseStore;->errorListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/BaseStore;->errorListeners:Ljava/util/List;

    .line 7
    .line 8
    check-cast p0, Ljava/lang/Iterable;

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Loi/l;

    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;->FileNotFound:Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;

    .line 27
    .line 28
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public abstract loadJsonPreferenceFile()Z
.end method

.method public final reload()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->loadJsonPreferenceFile()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->invokeErrorListeners()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final reset()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->clearJsonPreferenceFile()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->reload()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public abstract runMigration()V
.end method

.method public final save()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->saveJsonPreferenceFile()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract saveJsonPreferenceFile()V
.end method

.method public setErrorListener(Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/BaseStore;->errorListeners:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
