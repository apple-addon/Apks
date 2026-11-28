.class public final Lja/J;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lja/J;

.field public static final b:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ljava/lang/String;

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final l:Ljava/lang/String;

.field public static final m:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final n:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lja/J;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lja/J;->a:Lja/J;

    .line 7
    .line 8
    const-string v0, "key_download_location"

    .line 9
    .line 10
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lja/J;->b:LO2/e$a;

    .line 15
    .line 16
    sget-object v0, LMa/b$b;->DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

    .line 17
    .line 18
    invoke-virtual {v0}, LMa/b$b;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "toString(...)"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lja/J;->c:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "key_download_on_cellular"

    .line 30
    .line 31
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lja/J;->d:LO2/e$a;

    .line 36
    .line 37
    const-string v0, "key_downloaded_asset_metadata_migration_completed"

    .line 38
    .line 39
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lja/J;->e:LO2/e$a;

    .line 44
    .line 45
    const-string v0, "key_downloaded_asset_metadata_migration_needed"

    .line 46
    .line 47
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lja/J;->f:LO2/e$a;

    .line 52
    .line 53
    const-string v0, "key_extra_logs_downloads"

    .line 54
    .line 55
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lja/J;->g:LO2/e$a;

    .line 60
    .line 61
    const-string v0, "key_is_downloader_paused"

    .line 62
    .line 63
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lja/J;->h:LO2/e$a;

    .line 68
    .line 69
    const-string v0, "key_isdownloads_migrated"

    .line 70
    .line 71
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lja/J;->i:LO2/e$a;

    .line 76
    .line 77
    const-string v0, "key_should_restart_download_service"

    .line 78
    .line 79
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Lja/J;->j:LO2/e$a;

    .line 84
    .line 85
    const-string v0, "is_downloaded_section_disabled_after_downloads"

    .line 86
    .line 87
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 88
    .line 89
    .line 90
    const-string v0, "media_storage_location"

    .line 91
    .line 92
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Lja/J;->k:LO2/e$a;

    .line 97
    .line 98
    const-string v0, "APPSPACE"

    .line 99
    .line 100
    sput-object v0, Lja/J;->l:Ljava/lang/String;

    .line 101
    .line 102
    const-string v0, "media_sdcard_absolute_path"

    .line 103
    .line 104
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sput-object v0, Lja/J;->m:LO2/e$a;

    .line 109
    .line 110
    const-string v0, "key_sdcard_lastmodifiedtime"

    .line 111
    .line 112
    invoke-static {v0}, LO2/h;->c(Ljava/lang/String;)LO2/e$a;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sput-object v0, Lja/J;->n:LO2/e$a;

    .line 117
    .line 118
    return-void
.end method

.method public static final a()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lja/J;->b:LO2/e$a;

    .line 11
    .line 12
    sget-object v2, Lja/J;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;

    .line 19
    .line 20
    return-object v0
.end method

.method public static final c()Lcom/apple/android/music/download/g;
    .locals 3

    .line 1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->f()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lja/J;->k:LO2/e$a;

    .line 11
    .line 12
    sget-object v2, Lja/J;->l:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;

    .line 19
    .line 20
    :try_start_0
    invoke-static {v0}, Lcom/apple/android/music/download/g;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/download/g;

    .line 21
    .line 22
    .line 23
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-object v0

    .line 25
    :catch_0
    sget-object v0, Lcom/apple/android/music/download/g;->APPSPACE:Lcom/apple/android/music/download/g;

    .line 26
    .line 27
    return-object v0
.end method

.method public static final d()Z
    .locals 3

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lmb/b;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lmb/b;->b(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    return v0

    .line 28
    :cond_0
    sget-object v0, Lja/J;->a:Lja/J;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    sget-object v2, Lja/J;->d:LO2/e$a;

    .line 40
    .line 41
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    return v0
.end method

.method public static final e()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->f()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lja/J;->m:LO2/e$a;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/CharSequence;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    :cond_0
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public static f()Lja/E0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/apple/android/music/AppleMusicApplication;->l:Lai/t;

    .line 8
    .line 9
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lja/E0;

    .line 14
    .line 15
    return-object v0
.end method

.method public static g()Lja/E0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static final h()Z
    .locals 3

    .line 1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v2, Lja/J;->i:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method public static i(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lja/J;->b:LO2/e$a;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0, p1}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 12
    .line 13
    if-ne p0, p1, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public static j(Lcom/apple/android/music/download/g;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lja/J;->f()Lja/E0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lja/J;->k:LO2/e$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, v1, p0, p1}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 18
    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method


# virtual methods
.method public final b(Lgi/c;)Ljava/lang/Enum;
    .locals 4

    .line 1
    instance-of v0, p1, Lja/D;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lja/D;

    .line 7
    .line 8
    iget v1, v0, Lja/D;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lja/D;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lja/D;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lja/D;-><init>(Lja/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lja/D;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lja/D;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lja/D;->a:Lja/J;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lja/J;->f()Lja/E0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p0, v0, Lja/D;->a:Lja/J;

    .line 58
    .line 59
    iput v3, v0, Lja/D;->d:I

    .line 60
    .line 61
    sget-object v2, Lja/J;->k:LO2/e$a;

    .line 62
    .line 63
    sget-object v3, Lja/J;->l:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v2, v3, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/download/g;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/download/g;

    .line 78
    .line 79
    .line 80
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    return-object p0

    .line 82
    :catch_0
    sget-object p0, Lcom/apple/android/music/download/g;->APPSPACE:Lcom/apple/android/music/download/g;

    .line 83
    .line 84
    return-object p0
.end method
