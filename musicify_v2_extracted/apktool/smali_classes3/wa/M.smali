.class public final Lwa/M;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LGj/n;

.field public static final b:LGj/n;

.field public static final c:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LGj/n;

    .line 2
    .line 3
    const-string v1, "^<(\\w+)>(.*?)</\\1>(.*)$"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lwa/M;->a:LGj/n;

    .line 9
    .line 10
    new-instance v0, LGj/n;

    .line 11
    .line 12
    const-string v1, "<[^>]+>.*?</[^>]+>"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lwa/M;->b:LGj/n;

    .line 18
    .line 19
    sget-object v2, Lcom/apple/android/music/utils/G;->a:Ljava/lang/String;

    .line 20
    .line 21
    const-string v4, "com.google.android.apps.messaging"

    .line 22
    .line 23
    const-string v5, "com.facebook.katana"

    .line 24
    .line 25
    const-string v3, "com.whatsapp"

    .line 26
    .line 27
    const-string v6, "com.instagram.android"

    .line 28
    .line 29
    const-string v7, "com.snapchat.android"

    .line 30
    .line 31
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lbi/L;->p([Ljava/lang/Object;)Ljava/util/HashSet;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lwa/M;->c:Ljava/util/HashSet;

    .line 40
    .line 41
    return-void
.end method
