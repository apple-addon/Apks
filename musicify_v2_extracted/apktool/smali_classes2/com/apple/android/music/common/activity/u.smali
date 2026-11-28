.class public final synthetic Lcom/apple/android/music/common/activity/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/common/activity/u;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(LVe/k;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, LVe/k;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    const-wide/16 v0, 0x2d

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-wide p0, p0, Lcom/apple/android/music/common/activity/u;->a:J

    .line 16
    .line 17
    add-long/2addr v0, p0

    .line 18
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide p0

    .line 24
    const-wide/16 v2, 0x4e20

    .line 25
    .line 26
    add-long/2addr p0, v2

    .line 27
    invoke-static {p0, p1}, LBj/a;->c(J)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, LBj/a;->c(J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sput-object p0, Lja/c;->c0:Ljava/lang/Long;

    .line 38
    .line 39
    sget-object p0, Lja/c;->a:Lja/c;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, Lja/c;->Q:LO2/e$a;

    .line 49
    .line 50
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, p1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 59
    .line 60
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    return-void
.end method
