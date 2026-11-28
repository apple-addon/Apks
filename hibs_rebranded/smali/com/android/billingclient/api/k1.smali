.class public final Lcom/android/billingclient/api/k1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/List;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public final b:Lcom/android/billingclient/api/o;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/o;Ljava/util/List;)V
    .locals 0
    .param p2    # Ljava/util/List;
        .annotation build Lf/Q;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/android/billingclient/api/k1;->a:Ljava/util/List;

    iput-object p1, p0, Lcom/android/billingclient/api/k1;->b:Lcom/android/billingclient/api/o;

    return-void
.end method


# virtual methods
.method public final a()Lcom/android/billingclient/api/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/k1;->b:Lcom/android/billingclient/api/o;

    return-object v0
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/k1;->a:Ljava/util/List;

    return-object v0
.end method
