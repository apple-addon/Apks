.class public final Lcom/apple/android/music/AppleMusicApplication$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/AppleMusicApplication;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a()Landroid/content/Context;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getApplicationContext(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static b()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/mediaservices/utils/a$b;->CRASHLYTICS_ERROR_REPORTER:Lcom/apple/android/mediaservices/utils/a$b;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/mediaservices/utils/a;->a(Lcom/apple/android/mediaservices/utils/a$b;)Lcom/apple/android/mediaservices/utils/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/apple/android/mediaservices/utils/a;->a:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;->get()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterNative;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;

    .line 14
    .line 15
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-direct {v2, v3}, Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;-><init>(Lcom/google/firebase/crashlytics/FirebaseCrashlytics;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterNative;->setErrorReporterCallback(Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public static c()Lcom/apple/android/music/AppleMusicApplication;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "instance"

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public static d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->U:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 8
    .line 9
    return-object v0
.end method
