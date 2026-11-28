.class public Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;
.super Landroid/app/IntentService;
.source "MusicApp"


# static fields
.field public static final synthetic c:I


# instance fields
.field public a:Z

.field public b:Ljava/io/File;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "DownloadManagerMigrationStepService"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroid/app/IntentService;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->a:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onHandleIntent(Landroid/content/Intent;)V
    .locals 2

    .line 1
    sget-object p1, Lja/J;->a:Lja/J;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v1, Lja/J;->f:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {p1, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object v1, Lja/J;->e:LO2/e$a;

    .line 31
    .line 32
    invoke-virtual {p1, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    invoke-direct {p1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedAssets()Lzh/m;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v0, LC2/c;

    .line 73
    .line 74
    const/4 v1, 0x6

    .line 75
    invoke-direct {v0, p0, v1}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 79
    .line 80
    invoke-virtual {p1, v0, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 81
    .line 82
    .line 83
    :cond_0
    return-void
.end method
