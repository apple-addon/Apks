.class public Lcom/apple/android/music/common/AppSettingsViewModel;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "AppSettingsViewModel"


# instance fields
.field private invoiceSettingsObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/model/InvoiceSettingsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private isInvoiceSeenByUser:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/AppSettingsViewModel;->invoiceSettingsObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/common/AppSettingsViewModel;)Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/AppSettingsViewModel;->invoiceSettingsObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/common/AppSettingsViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/AppSettingsViewModel;->isInvoiceSeenByUser:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public getInvoiceSettings()V
    .locals 2

    .line 1
    sget-object v0, Lkb/t;->a:Lcom/google/gson/Gson;

    .line 2
    .line 3
    new-instance v0, Lkb/r;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v1, LMh/a;

    .line 9
    .line 10
    invoke-direct {v1, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/apple/android/music/common/AppSettingsViewModel$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/AppSettingsViewModel$a;-><init>(Lcom/apple/android/music/common/AppSettingsViewModel;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public getInvoiceSettingsObservable()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/model/InvoiceSettingsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/AppSettingsViewModel;->invoiceSettingsObservable:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public isInvoiceSeenByUser()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/AppSettingsViewModel;->isInvoiceSeenByUser:Z

    .line 2
    .line 3
    return p0
.end method

.method public updateInvoiceSettings(Ljava/lang/Boolean;Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    sget-object v0, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/model/InvoiceSettingsResponse;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/model/InvoiceSettingsResponse;-><init>(ZZ)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object p2, Lcom/apple/android/music/model/InvoiceSettingsResponse;->Companion:Lcom/apple/android/music/model/InvoiceSettingsResponse$Companion;

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/model/InvoiceSettingsResponse$Companion;->serializer()Lbk/c;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p1, p2, v0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object p2, Lkb/t;->a:Lcom/google/gson/Gson;

    .line 32
    .line 33
    new-instance p2, Lkb/s;

    .line 34
    .line 35
    invoke-direct {p2, p1}, Lkb/s;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, LMh/a;

    .line 39
    .line 40
    invoke-direct {p1, p2}, LMh/a;-><init>(Lzh/p;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance p2, Lcom/apple/android/music/common/AppSettingsViewModel$b;

    .line 52
    .line 53
    invoke-direct {p2, p0}, Lcom/apple/android/music/common/AppSettingsViewModel$b;-><init>(Lcom/apple/android/music/common/AppSettingsViewModel;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 57
    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p1, p2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 66
    .line 67
    .line 68
    return-void
.end method
