.class public final Lcom/android/billingclient/api/v$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/android/billingclient/api/w1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/android/billingclient/api/d1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/android/billingclient/api/v$a;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/android/billingclient/api/v;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/v;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/android/billingclient/api/v;-><init>(Lcom/android/billingclient/api/d1;)V

    return-object v0
.end method
