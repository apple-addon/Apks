.class public abstract Lcom/android/billingclient/api/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/android/billingclient/api/h$b;,
        Lcom/android/billingclient/api/h$c;,
        Lcom/android/billingclient/api/h$e;,
        Lcom/android/billingclient/api/h$a;,
        Lcom/android/billingclient/api/h$d;,
        Lcom/android/billingclient/api/h$f;,
        Lcom/android/billingclient/api/h$g;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static k(Landroid/content/Context;)Lcom/android/billingclient/api/h$b;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/d;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/h$b;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/android/billingclient/api/h$b;-><init>(Landroid/content/Context;Lcom/android/billingclient/api/J1;)V

    return-object v0
.end method


# virtual methods
.method public abstract a(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/c;)V
    .param p1    # Lcom/android/billingclient/api/b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract b(Lcom/android/billingclient/api/p;Lcom/android/billingclient/api/q;)V
    .param p1    # Lcom/android/billingclient/api/p;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/q;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract c(Lcom/android/billingclient/api/u;)V
    .param p1    # Lcom/android/billingclient/api/u;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/v1;
    .end annotation

    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract createAlternativeBillingOnlyReportingDetailsAsync(Lcom/android/billingclient/api/g;)V
    .param p1    # Lcom/android/billingclient/api/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/t1;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation

    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract d()V
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract e(Lcom/android/billingclient/api/v;Lcom/android/billingclient/api/m;)V
    .param p1    # Lcom/android/billingclient/api/v;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/m;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/w1;
    .end annotation

    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract f()I
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract g(Lcom/android/billingclient/api/r;)V
    .param p1    # Lcom/android/billingclient/api/r;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/v1;
    .end annotation

    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract h(Ljava/lang/String;)Lcom/android/billingclient/api/o;
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract i()Z
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract isAlternativeBillingOnlyAvailableAsync(Lcom/android/billingclient/api/d;)V
    .param p1    # Lcom/android/billingclient/api/d;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/t1;
    .end annotation

    .annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
    .end annotation

    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract j(Landroid/app/Activity;Lcom/android/billingclient/api/n;)Lcom/android/billingclient/api/o;
    .param p1    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/n;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/l0;
    .end annotation
.end method

.method public abstract l(Lcom/android/billingclient/api/F;Lcom/android/billingclient/api/B;)V
    .param p1    # Lcom/android/billingclient/api/F;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/B;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract m(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/D;)V
    .param p1    # Lcom/android/billingclient/api/I;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/D;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation
.end method

.method public abstract n(Landroid/app/Activity;Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/o;
    .param p1    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/e;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/t1;
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/l0;
    .end annotation
.end method

.method public abstract o(Landroid/app/Activity;Lcom/android/billingclient/api/s;)Lcom/android/billingclient/api/o;
    .param p1    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/s;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/v1;
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/l0;
    .end annotation
.end method

.method public abstract p(Landroid/app/Activity;Lcom/android/billingclient/api/w;Lcom/android/billingclient/api/x;)Lcom/android/billingclient/api/o;
    .param p1    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/android/billingclient/api/w;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lcom/android/billingclient/api/x;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/l0;
    .end annotation
.end method

.method public abstract q(Lcom/android/billingclient/api/k;)V
    .param p1    # Lcom/android/billingclient/api/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/d;
    .end annotation
.end method
