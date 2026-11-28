.class public final Lja/C0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LN2/c;

.field public static final c:LN2/c;

.field public static final d:LN2/c;

.field public static final e:LN2/c;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const/4 v0, 0x4

    .line 2
    new-instance v1, Lkotlin/jvm/internal/x;

    .line 3
    .line 4
    const-class v2, Lja/C0;

    .line 5
    .line 6
    const-string v3, "settingsDataStore"

    .line 7
    .line 8
    const-string v4, "getSettingsDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    invoke-direct {v1, v2, v3, v4, v5}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 15
    .line 16
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v4, "navigationDataStore"

    .line 21
    .line 22
    const-string v6, "getNavigationDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    .line 23
    .line 24
    invoke-static {v2, v4, v6, v5, v3}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    const-string v6, "mediaPreferencesDataStore"

    .line 29
    .line 30
    const-string v7, "getMediaPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    .line 31
    .line 32
    invoke-static {v2, v6, v7, v5, v3}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    const-string v7, "encryptedTokensDataStore"

    .line 37
    .line 38
    const-string v8, "getEncryptedTokensDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    .line 39
    .line 40
    invoke-static {v2, v7, v8, v5, v3}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-array v3, v0, [Lvi/l;

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    aput-object v1, v3, v7

    .line 48
    .line 49
    aput-object v4, v3, v5

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    aput-object v6, v3, v1

    .line 53
    .line 54
    const/4 v1, 0x3

    .line 55
    aput-object v2, v3, v1

    .line 56
    .line 57
    sput-object v3, Lja/C0;->a:[Lvi/l;

    .line 58
    .line 59
    new-instance v1, LSa/z;

    .line 60
    .line 61
    const/4 v2, 0x5

    .line 62
    invoke-direct {v1, v2}, LSa/z;-><init>(I)V

    .line 63
    .line 64
    .line 65
    const-string v2, "settings"

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    const/16 v4, 0xa

    .line 69
    .line 70
    invoke-static {v2, v3, v1, v4}, LEg/b;->e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    sput-object v1, Lja/C0;->b:LN2/c;

    .line 75
    .line 76
    const-string v1, "navigation"

    .line 77
    .line 78
    const/16 v2, 0xe

    .line 79
    .line 80
    invoke-static {v1, v3, v3, v2}, LEg/b;->e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    sput-object v1, Lja/C0;->c:LN2/c;

    .line 85
    .line 86
    new-instance v1, Lcom/apple/android/music/common/views/N0;

    .line 87
    .line 88
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

    .line 89
    .line 90
    .line 91
    const-string v0, "media_preferences"

    .line 92
    .line 93
    invoke-static {v0, v3, v1, v4}, LEg/b;->e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Lja/C0;->d:LN2/c;

    .line 98
    .line 99
    const-string v0, "encrypted_tokens"

    .line 100
    .line 101
    invoke-static {v0, v3, v3, v2}, LEg/b;->e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sput-object v0, Lja/C0;->e:LN2/c;

    .line 106
    .line 107
    return-void
.end method

.method public static final a(Landroid/content/Context;)LK2/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "LK2/i<",
            "LO2/e;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lja/C0;->a:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    sget-object v1, Lja/C0;->c:LN2/c;

    .line 7
    .line 8
    invoke-virtual {v1, p0, v0}, LN2/c;->a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LK2/i;

    .line 13
    .line 14
    return-object p0
.end method
