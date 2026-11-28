.class public LR/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR/a$b;,
        LR/a$e;,
        LR/a$c;,
        LR/a$d;
    }
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->c:Lf/c0$a;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR/a;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method

.method public static c(Landroid/content/Context;)LR/a;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, LR/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LR/a;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/X;
        value = 0x17
    .end annotation

    .line 1
    invoke-static {p0}, LR/a$b;->c(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;)LR/a$e;
    .locals 0
    .annotation build Lf/X;
        value = 0x17
    .end annotation

    .line 1
    invoke-static {p0}, LR/a$b;->f(Ljava/lang/Object;)LR/a$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static h(LR/a$c;)Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
    .locals 1
    .annotation build Lf/X;
        value = 0x17
    .end annotation

    .line 1
    new-instance v0, LR/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LR/a$a;-><init>(LR/a$c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static i(LR/a$e;)Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;
    .locals 0
    .annotation build Lf/X;
        value = 0x17
    .end annotation

    .line 1
    invoke-static {p0}, LR/a$b;->g(LR/a$e;)Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a(LR/a$e;ILY/e;LR/a$c;Landroid/os/Handler;)V
    .locals 6
    .param p1    # LR/a$e;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # LY/e;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # LR/a$c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p5    # Landroid/os/Handler;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/b0;
        value = "android.permission.USE_FINGERPRINT"
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, LY/e;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Landroid/os/CancellationSignal;

    .line 8
    .line 9
    :goto_0
    move-object v3, p3

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 p3, 0x0

    .line 12
    goto :goto_0

    .line 13
    :goto_1
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move v2, p2

    .line 16
    move-object v4, p4

    .line 17
    move-object v5, p5

    .line 18
    invoke-virtual/range {v0 .. v5}, LR/a;->b(LR/a$e;ILandroid/os/CancellationSignal;LR/a$c;Landroid/os/Handler;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public b(LR/a$e;ILandroid/os/CancellationSignal;LR/a$c;Landroid/os/Handler;)V
    .locals 7
    .param p1    # LR/a$e;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/CancellationSignal;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # LR/a$c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p5    # Landroid/os/Handler;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/b0;
        value = "android.permission.USE_FINGERPRINT"
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LR/a;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v0}, LR/a;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, LR/a;->i(LR/a$e;)Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {p4}, LR/a;->h(LR/a$c;)Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    move-object v3, p3

    .line 24
    move v4, p2

    .line 25
    move-object v6, p5

    .line 26
    invoke-static/range {v1 .. v6}, LR/a$b;->a(Ljava/lang/Object;Ljava/lang/Object;Landroid/os/CancellationSignal;ILjava/lang/Object;Landroid/os/Handler;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public e()Z
    .locals 3
    .annotation build Lf/b0;
        value = "android.permission.USE_FINGERPRINT"
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LR/a;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, LR/a;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, LR/a$b;->d(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    :cond_0
    return v2
.end method

.method public f()Z
    .locals 3
    .annotation build Lf/b0;
        value = "android.permission.USE_FINGERPRINT"
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LR/a;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, LR/a;->d(Landroid/content/Context;)Landroid/hardware/fingerprint/FingerprintManager;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, LR/a$b;->e(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    :cond_0
    return v2
.end method
