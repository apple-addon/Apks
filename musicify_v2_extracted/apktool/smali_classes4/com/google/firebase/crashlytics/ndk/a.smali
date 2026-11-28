.class public final synthetic Lcom/google/firebase/crashlytics/ndk/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lpg/d;


# instance fields
.field public final synthetic a:Lcom/google/firebase/crashlytics/ndk/CrashlyticsNdkRegistrar;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/crashlytics/ndk/CrashlyticsNdkRegistrar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/ndk/a;->a:Lcom/google/firebase/crashlytics/ndk/CrashlyticsNdkRegistrar;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lpg/v;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/ndk/a;->a:Lcom/google/firebase/crashlytics/ndk/CrashlyticsNdkRegistrar;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-class p0, Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lpg/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Landroid/content/Context;

    .line 13
    .line 14
    const-string p1, "com.google.firebase.crashlytics.unity_version"

    .line 15
    .line 16
    const-string v0, "string"

    .line 17
    .line 18
    invoke-static {p0, p1, v0}, Lvg/h;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 v0, 0x1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    move p1, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    xor-int/2addr p1, v0

    .line 29
    new-instance v0, LFg/a;

    .line 30
    .line 31
    new-instance v1, Lcom/google/firebase/crashlytics/ndk/JniNativeApi;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/google/firebase/crashlytics/ndk/JniNativeApi;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, LBg/g;

    .line 37
    .line 38
    invoke-direct {v2, p0}, LBg/g;-><init>(Landroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v0, p0, v1, v2}, LFg/a;-><init>(Landroid/content/Context;LFg/c;LBg/g;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, LFg/b;

    .line 45
    .line 46
    invoke-direct {p0, v0, p1}, LFg/b;-><init>(LFg/a;Z)V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method
