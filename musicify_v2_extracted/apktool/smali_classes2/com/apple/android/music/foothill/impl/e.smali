.class public final Lcom/apple/android/music/foothill/impl/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lg7/d;

.field public b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

.field public c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

.field public d:Z

.field public e:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lg7/d;)V
    .locals 0

    .line 1
    const-string p1, "connector"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/apple/android/music/foothill/impl/e;->a:Lg7/d;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->f()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/ArrayList;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    new-instance v0, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lorg/bytedeco/javacpp/IntPointer;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    filled-new-array {v2}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v1, v3}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 18
    .line 19
    .line 20
    sget-object v3, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 21
    .line 22
    invoke-virtual {v3, p0, v0, v1}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGetSubscriptionStatus(ILcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-static {v3}, LH1/a;->n(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    :goto_0
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo"

    .line 45
    .line 46
    if-ge v2, p0, :cond_0

    .line 47
    .line 48
    int-to-long v4, v2

    .line 49
    invoke-virtual {v0, v4, v5}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast v4, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;

    .line 57
    .line 58
    new-instance v3, LS8/f;

    .line 59
    .line 60
    invoke-virtual {v4}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->getAccountID()J

    .line 61
    .line 62
    .line 63
    move-result-wide v5

    .line 64
    invoke-virtual {v4}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->getState()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    invoke-direct {v3, v5, v6, v4}, LS8/f;-><init>(JI)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    const-wide/16 v4, 0x0

    .line 78
    .line 79
    invoke-virtual {v0, v4, v5}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast p0, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;

    .line 87
    .line 88
    sget-object p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-static {p0}, LH1/a;->n(I)V

    .line 95
    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_1
    sget-object v0, LR8/a;->Failed:LR8/a;

    .line 99
    .line 100
    new-instance v1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    const-string v2, "FairPlayGetSubscriptionStatus returned null ("

    .line 103
    .line 104
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string p0, ")"

    .line 111
    .line 112
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-static {v0, p0}, LH1/a;->m(LR8/a;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const/4 p0, 0x0

    .line 123
    throw p0
.end method

.method public final b()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/foothill/impl/e;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sget-object v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 11
    .line 12
    invoke-virtual {v2, v0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayIsValidContext(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_0
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->c()V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/foothill/impl/e;->e:Ljava/lang/Integer;

    .line 37
    .line 38
    return-object p0
.end method

.method public final c()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGetGUID(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-static {v2}, LH1/a;->n(I)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/foothill/impl/e;->a:Lg7/d;

    .line 16
    .line 17
    invoke-virtual {v2}, Lg7/d;->b()Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Lorg/bytedeco/javacpp/IntPointer;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    filled-new-array {v4}, [I

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-direct {v3, v4}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-virtual {v1, v4, v0, v2, v3}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayInitContext(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Ljava/lang/String;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-static {v1}, LH1/a;->n(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/apple/android/music/foothill/impl/e;->e:Ljava/lang/Integer;

    .line 58
    .line 59
    return-void
.end method

.method public final d([B)V
    .locals 7

    .line 1
    const-string v0, "bytes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v5, Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;

    .line 7
    .line 8
    invoke-direct {v5}, Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v6, Lorg/bytedeco/javacpp/IntPointer;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    filled-new-array {v0}, [I

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {v6, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 26
    .line 27
    array-length v4, p1

    .line 28
    move-object v3, p1

    .line 29
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayImportKeybagWithContentDeletion(I[BILcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-static {p0}, LH1/a;->n(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1, v5}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {p0}, LH1/a;->n(I)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-virtual {v1, v5}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final e([B)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Ljava/util/List<",
            "LS8/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    new-instance v4, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;

    .line 6
    .line 7
    invoke-direct {v4}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v5, Lorg/bytedeco/javacpp/IntPointer;

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    filled-new-array {p0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v5, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 21
    .line 22
    array-length v3, p1

    .line 23
    move-object v2, p1

    .line 24
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayImportSubscriptionBag(I[BILcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {p1}, LH1/a;->n(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    new-instance v0, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    :goto_0
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo"

    .line 50
    .line 51
    if-ge p0, p1, :cond_1

    .line 52
    .line 53
    int-to-long v2, p0

    .line 54
    invoke-virtual {v4, v2, v3}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    check-cast v2, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;

    .line 62
    .line 63
    new-instance v1, LS8/f;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->getAccountID()J

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->getState()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-direct {v1, v5, v6, v2}, LS8/f;-><init>(JI)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    add-int/lit8 p0, p0, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    const-wide/16 p0, 0x0

    .line 83
    .line 84
    invoke-virtual {v4, p0, p1}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast p0, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;

    .line 92
    .line 93
    sget-object p0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 94
    .line 95
    invoke-virtual {p0, v4}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    invoke-static {p0}, LH1/a;->n(I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_4

    .line 114
    .line 115
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    check-cast p1, LS8/f;

    .line 120
    .line 121
    iget-wide v1, p1, LS8/f;->a:J

    .line 122
    .line 123
    iget p1, p1, LS8/f;->b:I

    .line 124
    .line 125
    if-nez p1, :cond_2

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    const/4 v1, 0x1

    .line 129
    if-ne p1, v1, :cond_3

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    const/4 v1, 0x2

    .line 133
    goto :goto_1

    .line 134
    :cond_4
    return-object v0
.end method

.method public final f()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGetGUID(Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-static {v2}, LH1/a;->n(I)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 16
    .line 17
    invoke-direct {v2}, Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPInit(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-static {v1}, LH1/a;->n(I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 28
    .line 29
    iput-object v2, p0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->c()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final g(IJ)[B
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    new-instance v6, Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    .line 7
    invoke-direct {v6}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v7, Lorg/bytedeco/javacpp/IntPointer;

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    filled-new-array {p0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v7, p0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    move v5, p1

    .line 24
    move-wide v2, p2

    .line 25
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGenerateKeybagRequestWithTransactionType(IJIILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p0}, LH1/a;->n(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    int-to-long p0, p0

    .line 37
    invoke-static {v6, p0, p1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, [B

    .line 46
    .line 47
    invoke-virtual {v0, v6}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 48
    .line 49
    .line 50
    return-object p0
.end method

.method public final h()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->b()Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    new-instance v0, LR8/b;

    .line 13
    .line 14
    sget-object v1, LR8/a;->Failed:LR8/a;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const-string v2, "Can not create a context identifier."

    .line 19
    .line 20
    const/16 v5, 0xc

    .line 21
    .line 22
    invoke-direct/range {v0 .. v5}, LR8/b;-><init>(LR8/a;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Exception;I)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final i([B)[B
    .locals 7

    .line 1
    const-string v0, "dataToSign"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v5, Lorg/bytedeco/javacpp/BytePointer;

    .line 7
    .line 8
    invoke-direct {v5}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v6, Lorg/bytedeco/javacpp/IntPointer;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    filled-new-array {v0}, [I

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {v6, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 24
    .line 25
    array-length v4, p1

    .line 26
    move-object v3, p1

    .line 27
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPSign(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {p0}, LH1/a;->n(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v6}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    int-to-long p0, p0

    .line 39
    invoke-static {v5, p0, p1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v1, v5}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 44
    .line 45
    .line 46
    return-object p0
.end method

.method public final j(J[BI)[B
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    new-instance v7, Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    .line 7
    invoke-direct {v7}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v8, Lorg/bytedeco/javacpp/IntPointer;

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    filled-new-array {p0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v8, p0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 21
    .line 22
    array-length v6, p3

    .line 23
    move-wide v2, p1

    .line 24
    move-object v5, p3

    .line 25
    move v4, p4

    .line 26
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGenerateSubscriptionBagRequest(IJI[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-static {p0}, LH1/a;->n(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/Pointer;->capacity()J

    .line 34
    .line 35
    .line 36
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    int-to-long p0, p0

    .line 41
    invoke-static {v7, p0, p1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, [B

    .line 50
    .line 51
    invoke-virtual {v0, v7}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 52
    .line 53
    .line 54
    return-object p0
.end method
