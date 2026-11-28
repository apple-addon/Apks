.class public interface abstract Lmb/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "phone"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    instance-of v0, p0, Landroid/telephony/TelephonyManager;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p0, Landroid/telephony/TelephonyManager;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public static f()Lmb/a;
    .locals 1
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/a;->f()Lmb/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract a(Landroid/content/Context;)Z
.end method

.method public abstract b(Landroid/content/Context;)Z
.end method

.method public abstract d(Landroid/content/Context;)Ljava/lang/String;
.end method

.method public abstract e(Landroid/content/Context;)Z
.end method

.method public abstract g(Landroid/content/Context;)Z
.end method

.method public abstract h(Landroid/content/Context;)Z
.end method
