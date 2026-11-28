.class public Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static instance:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;


# instance fields
.field private final context:Landroid/content/Context;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;->context:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method

.method public static newInstance(Landroid/content/Context;)Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;->instance:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;->instance:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;->instance:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public getItem(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object p0, Lja/I0;->a:Lja/I0;

    .line 2
    .line 3
    const-string p0, "name"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lja/I0;->b(LO2/e$a;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public setItem(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object p0, Lja/I0;->a:Lja/I0;

    .line 2
    .line 3
    const-string p0, "name"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object p1, Lja/I0;->a:Lja/I0;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, p0, p2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
