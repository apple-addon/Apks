.class public final synthetic Ls6/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# instance fields
.field public final synthetic a:Ls6/c;


# direct methods
.method public synthetic constructor <init>(Ls6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/K;->a:Ls6/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ls6/K;->a:Ls6/c;

    .line 2
    .line 3
    check-cast p1, Lcom/android/billingclient/api/d;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
