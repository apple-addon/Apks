.class public final Lcom/apple/android/music/player/w0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/w0$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/player/w0;

.field public static final b:J

.field public static final c:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/player/w0$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/w0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/w0;->a:Lcom/apple/android/music/player/w0;

    .line 7
    .line 8
    sget v0, LHj/a;->d:I

    .line 9
    .line 10
    const/16 v0, 0x1f4

    .line 11
    .line 12
    sget-object v1, LHj/c;->MILLISECONDS:LHj/c;

    .line 13
    .line 14
    invoke-static {v0, v1}, LGj/a;->u(ILHj/c;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    sput-wide v0, Lcom/apple/android/music/player/w0;->b:J

    .line 19
    .line 20
    new-instance v0, Landroid/util/LruCache;

    .line 21
    .line 22
    const/16 v1, 0x64

    .line 23
    .line 24
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/android/music/player/w0;->c:Landroid/util/LruCache;

    .line 28
    .line 29
    return-void
.end method
