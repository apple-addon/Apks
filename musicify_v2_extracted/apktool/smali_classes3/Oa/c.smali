.class public final synthetic LOa/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z


# direct methods
.method public synthetic constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LOa/c;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/utils/s$a;->DEBUG_SETTINGS:Lcom/apple/android/music/utils/s$a;

    .line 8
    .line 9
    const-string v2, "auditSource"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v2, -0x1

    .line 15
    .line 16
    iget-boolean p0, p0, LOa/c;->a:Z

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v3, p0}, Lcom/apple/android/music/utils/s;->f(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
