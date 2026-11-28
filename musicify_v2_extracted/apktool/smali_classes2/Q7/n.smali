.class public final LQ7/n;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ7/n$a;,
        LQ7/n$b;
    }
.end annotation


# static fields
.field public static final a:LQ7/n$a;

.field public static final b:Lcom/apple/android/music/model/notifications/InappPayload;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ7/n$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQ7/n;->a:LQ7/n$a;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/model/notifications/InappPayload;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "ERROR_PAYLOAD"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/notifications/InappPayload;->setId(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, LQ7/n;->b:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 19
    .line 20
    return-void
.end method
