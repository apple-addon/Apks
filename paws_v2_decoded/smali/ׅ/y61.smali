.class public abstract Lׅ/y61;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Landroid/net/Uri;

.field public static final А:I

.field public static final В:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/net/Uri$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "content"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v2, "com.maxmpz.audioplayer.data"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lׅ/y61;->В:Landroid/net/Uri;

    .line 23
    .line 24
    new-instance v0, Landroid/net/Uri$Builder;

    .line 25
    .line 26
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "com.maxmpz.audioplayer.aa"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lׅ/y61;->B:Landroid/net/Uri;

    .line 44
    .line 45
    const-string v0, "content://com.maxmpz.audioplayer.milk_presets/"

    .line 46
    .line 47
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    const/16 v0, 0xc8

    .line 51
    .line 52
    sput v0, Lׅ/y61;->А:I

    .line 53
    .line 54
    new-instance v0, Landroid/content/ComponentName;

    .line 55
    .line 56
    const-string v1, "com.maxmpz.audioplayer"

    .line 57
    .line 58
    const-string v2, "com.maxmpz.audioplayer.player.PlayerService"

    .line 59
    .line 60
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
