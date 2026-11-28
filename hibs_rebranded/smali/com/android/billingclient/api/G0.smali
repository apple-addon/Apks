.class public final synthetic Lcom/android/billingclient/api/G0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/e;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/q;

.field public final synthetic b:Lcom/android/billingclient/api/p;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/G0;->a:Lcom/android/billingclient/api/q;

    iput-object p2, p0, Lcom/android/billingclient/api/G0;->b:Lcom/android/billingclient/api/p;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/G0;->a:Lcom/android/billingclient/api/q;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/android/billingclient/api/G0;->b:Lcom/android/billingclient/api/p;

    .line 4
    .line 5
    check-cast p1, Lcom/android/billingclient/api/o;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/android/billingclient/api/p;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/q;->onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
