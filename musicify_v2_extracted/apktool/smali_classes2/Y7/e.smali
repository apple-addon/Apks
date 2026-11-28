.class public final LY7/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LY7/e;

.field public static final b:Lw2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw2/c<",
            "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;",
            ">;"
        }
    .end annotation
.end field

.field public static c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LY7/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY7/e;->a:LY7/e;

    .line 7
    .line 8
    new-instance v0, Lw2/c;

    .line 9
    .line 10
    const/16 v1, 0xa

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lw2/c;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LY7/e;->b:Lw2/c;

    .line 16
    .line 17
    return-void
.end method
