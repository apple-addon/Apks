.class public final Lcom/apple/android/music/commerce/WebViewModel$k;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/WebViewModel;->makeHttpRequest(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/WebViewModel;

.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/WebViewModel;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel$k;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/commerce/WebViewModel$k;->b:Landroid/os/Bundle;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/commerce/WebViewModel$k;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel$k;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getLoaderLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    instance-of v0, p2, Ltb/g;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    move-object v0, p2

    .line 20
    check-cast v0, Ltb/g;

    .line 21
    .line 22
    iget v0, v0, Ltb/g;->a:I

    .line 23
    .line 24
    const/16 v1, 0x191

    .line 25
    .line 26
    if-eq v0, v1, :cond_0

    .line 27
    .line 28
    const/16 v1, 0x193

    .line 29
    .line 30
    if-eq v0, v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v1, "javascript:"

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel$k;->c:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p0, "(\'"

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p0, "\');"

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_0
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel$k;->b:Landroid/os/Bundle;

    .line 79
    .line 80
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/WebViewModel;->setHttpRequestResumeBundle(Landroid/os/Bundle;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-eqz p0, :cond_1

    .line 88
    .line 89
    new-instance p0, Landroid/os/Bundle;

    .line 90
    .line 91
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    const-string p2, "intent_key_auth_context"

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string p2, "url"

    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_1
    const/4 p0, 0x0

    .line 120
    :goto_0
    new-instance p1, Lcom/apple/android/music/utils/StoreListener$c;

    .line 121
    .line 122
    invoke-direct {p1, p0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p1}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    return-void
.end method
