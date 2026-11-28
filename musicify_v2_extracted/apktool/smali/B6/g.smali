.class public final LB6/g;
.super LB6/f;
.source "MusicApp"


# direct methods
.method public static a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/g;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    new-instance v0, LB6/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LB6/f$a;->NONE:LB6/f$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/16 v2, 0x320

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {v1}, LB6/f$a;->a(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/16 v2, 0x258

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const/16 v2, 0xc8

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const/16 v2, 0xc9

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->isShareable()Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const/4 v1, 0x1

    .line 98
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 99
    .line 100
    .line 101
    return-object v0

    .line 102
    :cond_1
    new-instance p0, LA6/b;

    .line 103
    .line 104
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 105
    .line 106
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 107
    .line 108
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 109
    .line 110
    .line 111
    const-string v1, "ERROR Invalid SVGenre"

    .line 112
    .line 113
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 114
    .line 115
    .line 116
    throw p0
.end method
