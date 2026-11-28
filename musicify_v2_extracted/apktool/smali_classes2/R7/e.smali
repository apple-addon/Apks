.class public final LR7/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/model/notifications/InappPayload;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/notifications/InappPayload;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR7/e;->a:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lcom/apple/android/music/common/Q0;Lcom/apple/android/music/common/w0;)LMh/e;
    .locals 1

    .line 1
    new-instance v0, LR7/a;

    .line 2
    .line 3
    invoke-direct {v0, p3}, LR7/a;-><init>(Lcom/apple/android/music/common/w0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    new-instance v0, LR7/c;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2, p1}, LR7/c;-><init>(LR7/e;Lcom/apple/android/music/common/Q0;Lcom/apple/android/music/model/notifications/BannerTargetLocation;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3, v0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, LWh/a;->c:LOh/f;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance p1, LR7/d;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance p2, LMh/e;

    .line 31
    .line 32
    invoke-direct {p2, p0, p1}, LMh/e;-><init>(Lzh/m;LDh/e;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method
