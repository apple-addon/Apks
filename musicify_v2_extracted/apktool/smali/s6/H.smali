.class public final synthetic Ls6/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# instance fields
.field public final synthetic a:Ls6/j;


# direct methods
.method public synthetic constructor <init>(Ls6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/H;->a:Ls6/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/android/billingclient/api/d;

    .line 2
    .line 3
    new-instance v0, Ls6/o;

    .line 4
    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Ls6/o;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Ls6/H;->a:Ls6/j;

    .line 19
    .line 20
    invoke-interface {p0, p1, v0}, Ls6/j;->onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
