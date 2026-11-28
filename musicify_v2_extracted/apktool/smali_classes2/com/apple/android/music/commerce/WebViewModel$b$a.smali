.class public final Lcom/apple/android/music/commerce/WebViewModel$b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/WebViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/WebViewModel;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel$b$a;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/WebViewModel$b$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel$b$a;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setCarrierStatus(Lcom/apple/android/music/utils/y$c;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getCarrierWrapper$cp()Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    move-object v2, p1

    .line 23
    move-object v3, p2

    .line 24
    move v4, p3

    .line 25
    move-object v5, p4

    .line 26
    move-object v6, p5

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getCarrierResponseWrapped(Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel$b$a;->b:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    const-string p2, "javascript:"

    .line 39
    .line 40
    const-string p3, "(\'"

    .line 41
    .line 42
    const-string p4, "\');"

    .line 43
    .line 44
    invoke-static {p2, p0, p3, p1, p4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method
