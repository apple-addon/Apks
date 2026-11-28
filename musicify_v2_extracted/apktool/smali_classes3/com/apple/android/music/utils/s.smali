.class public final Lcom/apple/android/music/utils/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;
.implements Landroidx/lifecycle/A;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/s$a;,
        Lcom/apple/android/music/utils/s$b;,
        Lcom/apple/android/music/utils/s$c;,
        Lcom/apple/android/music/utils/s$d;
    }
.end annotation


# static fields
.field public static final c:Lcom/apple/android/music/utils/s$b;

.field public static d:LUj/d;

.field public static volatile e:Lcom/apple/android/music/utils/s;

.field public static volatile f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/BasePlaybackItem;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:LHh/i;

.field public b:Lcom/apple/android/music/utils/s$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/s$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/apple/android/music/utils/s;->d:LUj/d;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 24
    .line 25
    return-void
.end method

.method public static final a(Lcom/apple/android/music/utils/s;Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/utils/u;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/apple/android/music/utils/u;

    .line 10
    .line 11
    iget v1, v0, Lcom/apple/android/music/utils/u;->c:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lcom/apple/android/music/utils/u;->c:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/u;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/utils/u;-><init>(Lcom/apple/android/music/utils/s;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/utils/u;->a:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v1, v0, Lcom/apple/android/music/utils/u;->c:I

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-nez p0, :cond_3

    .line 59
    .line 60
    const/4 p0, 0x0

    .line 61
    return-object p0

    .line 62
    :cond_3
    new-instance v1, LN6/f$a;

    .line 63
    .line 64
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 65
    .line 66
    .line 67
    sget-object v3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 68
    .line 69
    iput-object v3, v1, LN6/h$a;->c:LN6/g$a;

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    iput-boolean v3, v1, LN6/h$a;->f:Z

    .line 73
    .line 74
    sget-object v3, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 75
    .line 76
    invoke-static {v3}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iput-object v3, v1, LN6/h$a;->a:LN6/l;

    .line 81
    .line 82
    sget-object v4, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 83
    .line 84
    iget-object v3, v3, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 85
    .line 86
    invoke-virtual {v4}, LN6/l$b;->a()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;->setOrderingType(I)V

    .line 91
    .line 92
    .line 93
    new-instance v3, LN6/f;

    .line 94
    .line 95
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 96
    .line 97
    .line 98
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 99
    .line 100
    invoke-virtual {p0, v3}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    iput v2, v0, Lcom/apple/android/music/utils/u;->c:I

    .line 105
    .line 106
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-ne p0, p1, :cond_4

    .line 111
    .line 112
    return-object p1

    .line 113
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 114
    .line 115
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    new-instance v0, Ljava/lang/Integer;

    .line 125
    .line 126
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 127
    .line 128
    .line 129
    return-object p0
.end method

.method public static final b(Lcom/apple/android/music/utils/s;JLgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p3, Lcom/apple/android/music/utils/v;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p3

    .line 9
    check-cast v0, Lcom/apple/android/music/utils/v;

    .line 10
    .line 11
    iget v1, v0, Lcom/apple/android/music/utils/v;->c:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lcom/apple/android/music/utils/v;->c:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/v;

    .line 24
    .line 25
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/utils/v;-><init>(Lcom/apple/android/music/utils/s;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/utils/v;->a:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v1, v0, Lcom/apple/android/music/utils/v;->c:I

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-nez p0, :cond_3

    .line 59
    .line 60
    const/4 p0, 0x0

    .line 61
    return-object p0

    .line 62
    :cond_3
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 63
    .line 64
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 65
    .line 66
    new-instance v4, LM6/d;

    .line 67
    .line 68
    invoke-direct {v4, v1, v3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 69
    .line 70
    .line 71
    new-instance p1, LN6/f$a;

    .line 72
    .line 73
    invoke-direct {p1}, LN6/f$a;-><init>()V

    .line 74
    .line 75
    .line 76
    const/4 p2, 0x0

    .line 77
    iput-boolean p2, p1, LN6/h$a;->f:Z

    .line 78
    .line 79
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 80
    .line 81
    iput-object p2, p1, LN6/h$a;->c:LN6/g$a;

    .line 82
    .line 83
    new-instance p2, LN6/f;

    .line 84
    .line 85
    invoke-direct {p2, p1}, LN6/f;-><init>(LN6/f$a;)V

    .line 86
    .line 87
    .line 88
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 89
    .line 90
    invoke-virtual {p0, v4, p2}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    iput v2, v0, Lcom/apple/android/music/utils/v;->c:I

    .line 95
    .line 96
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-ne p0, p3, :cond_4

    .line 101
    .line 102
    return-object p3

    .line 103
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 104
    .line 105
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    new-instance p2, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 117
    .line 118
    .line 119
    return-object p0
.end method

.method public static c(Ljava/util/List;)V
    .locals 4

    .line 1
    check-cast p0, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setNeedsRepair(Z)V

    .line 21
    .line 22
    .line 23
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static {v2, v0, v3, v1, v3}, Lcom/apple/android/music/download/controller/a;->c(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZZZ)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public static d(Lcom/apple/android/music/utils/s$a;LI8/c;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-static {}, Lja/J;->c()Lcom/apple/android/music/download/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lmb/b;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lmb/b;->a(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    sget-object v2, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 29
    .line 30
    iget-object v2, v2, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 31
    .line 32
    iget-object v2, v2, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 33
    .line 34
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    sget-object v3, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iget v3, p1, LI8/c;->a:I

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v4, " Downloads Audit result: source: "

    .line 54
    .line 55
    const-string v5, " downloadedItemCount: "

    .line 56
    .line 57
    const-string v6, "  numOfMissingAssets: "

    .line 58
    .line 59
    invoke-static {v4, v3, p0, v5, v6}, LJ3/G;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iget v3, p1, LI8/c;->b:I

    .line 64
    .line 65
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v3, "  numOfCorruptedAssets: "

    .line 69
    .line 70
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget v3, p1, LI8/c;->c:I

    .line 74
    .line 75
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v3, " numOfInvalidDownloadDates: "

    .line 79
    .line 80
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget v3, p1, LI8/c;->d:I

    .line 84
    .line 85
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v3, " numOfInvalidAssetSize  "

    .line 89
    .line 90
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget p1, p1, LI8/c;->e:I

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, " storageLocation: "

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p1, " isAppConnectedToWifi: "

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string p1, "  isAppInTheForeground: "

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string p1, " ExtraMessage: "

    .line 123
    .line 124
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    new-instance p1, Ljava/lang/Exception;

    .line 135
    .line 136
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-eqz p0, :cond_0

    .line 147
    .line 148
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    :cond_0
    return-void
.end method


# virtual methods
.method public final e(Lcom/apple/android/music/utils/s$a;JZ)V
    .locals 8

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    sget-object v0, Lcom/apple/android/music/utils/s;->d:LUj/d;

    .line 12
    .line 13
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 20
    .line 21
    sget-object v0, LXj/b;->b:LXj/b;

    .line 22
    .line 23
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/apple/android/music/utils/s;->d:LUj/d;

    .line 28
    .line 29
    :cond_1
    sget-object v0, Lcom/apple/android/music/utils/s;->d:LUj/d;

    .line 30
    .line 31
    new-instance v1, Lcom/apple/android/music/utils/s$e;

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v5, p0

    .line 35
    move-object v2, p1

    .line 36
    move-wide v3, p2

    .line 37
    move v6, p4

    .line 38
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/utils/s$e;-><init>(Lcom/apple/android/music/utils/s$a;JLcom/apple/android/music/utils/s;ZLkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x3

    .line 42
    const/4 p1, 0x0

    .line 43
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final f(Lcom/apple/android/music/utils/s$a;JZ)V
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/utils/s$f;

    .line 23
    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-wide v4, p2

    .line 27
    move v6, p4

    .line 28
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/utils/s$f;-><init>(Lcom/apple/android/music/utils/s;Lcom/apple/android/music/utils/s$a;JZ)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance p0, LKh/o;

    .line 35
    .line 36
    invoke-direct {p0, v0, v1}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lcom/apple/android/music/utils/s$g;->a:Lcom/apple/android/music/utils/s$g;

    .line 40
    .line 41
    sget-object p2, Lcom/apple/android/music/utils/s$h;->a:Lcom/apple/android/music/utils/s$h;

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iput-object p0, v2, Lcom/apple/android/music/utils/s;->a:LHh/i;

    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    move-object v2, p0

    .line 51
    move-object v3, p1

    .line 52
    move v6, p4

    .line 53
    const-wide/16 p0, -0x1

    .line 54
    .line 55
    invoke-virtual {v2, v3, p0, p1, v6}, Lcom/apple/android/music/utils/s;->e(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object p1, Landroidx/lifecycle/u$a;->ON_RESUME:Landroidx/lifecycle/u$a;

    .line 5
    .line 6
    if-ne p2, p1, :cond_0

    .line 7
    .line 8
    sget-object p1, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 9
    .line 10
    check-cast p1, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lmb/b;

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lmb/b;->a(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 44
    .line 45
    sget-object p2, Lcom/apple/android/music/utils/s$c;->PENDING_TO_FIX:Lcom/apple/android/music/utils/s$c;

    .line 46
    .line 47
    if-ne p1, p2, :cond_0

    .line 48
    .line 49
    sget-object p1, Lcom/apple/android/music/utils/s$c;->WAITING_TO_DOWNLOAD:Lcom/apple/android/music/utils/s$c;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 52
    .line 53
    sget-object p1, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/apple/android/music/utils/s;->c(Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 59
    .line 60
    iget-object p1, p1, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 61
    .line 62
    invoke-virtual {p1, p0}, Landroidx/lifecycle/D;->d(Landroidx/lifecycle/B;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    if-nez p1, :cond_4

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p1, Lcom/apple/android/music/utils/s$d;->a:[I

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    aget p1, p1, p2

    .line 20
    .line 21
    :goto_0
    const/4 p2, 0x1

    .line 22
    if-eq p1, p2, :cond_3

    .line 23
    .line 24
    const/4 p2, 0x2

    .line 25
    if-eq p1, p2, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    sget-object p1, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    sget-object p1, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 41
    .line 42
    check-cast p1, Ljava/util/Collection;

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    sget-object p1, Lcom/apple/android/music/utils/s;->d:LUj/d;

    .line 51
    .line 52
    new-instance p2, LI/q0;

    .line 53
    .line 54
    const/16 v0, 0x8

    .line 55
    .line 56
    invoke-direct {p2, p0, v0}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    const-string v0, "<this>"

    .line 60
    .line 61
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Lcom/apple/android/music/utils/I;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-direct {v0, p2, v1}, Lcom/apple/android/music/utils/I;-><init>(LI/q0;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    const/4 p2, 0x3

    .line 71
    invoke-static {p1, v1, v1, v0, p2}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 75
    .line 76
    .line 77
    sget-object p1, Lcom/apple/android/music/utils/s$c;->FINISHED:Lcom/apple/android/music/utils/s$c;

    .line 78
    .line 79
    iput-object p1, p0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    sget-object p1, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 83
    .line 84
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 85
    .line 86
    .line 87
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 88
    .line 89
    .line 90
    sget-object p1, Lcom/apple/android/music/utils/s$c;->FINISHED:Lcom/apple/android/music/utils/s$c;

    .line 91
    .line 92
    iput-object p1, p0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 93
    .line 94
    :cond_4
    return-void
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
