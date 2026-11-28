.class public final synthetic Ls6/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/h;

.field public final synthetic b:Lcom/android/billingclient/api/f;

.field public final synthetic c:Ls6/j;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;Ls6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/I;->a:Lcom/android/billingclient/api/h;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/I;->b:Lcom/android/billingclient/api/f;

    .line 7
    .line 8
    iput-object p3, p0, Ls6/I;->c:Ls6/j;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls6/I;->c:Ls6/j;

    .line 2
    .line 3
    iget-object v1, p0, Ls6/I;->a:Lcom/android/billingclient/api/h;

    .line 4
    .line 5
    iget-object p0, p0, Ls6/I;->b:Lcom/android/billingclient/api/f;

    .line 6
    .line 7
    invoke-static {v1, p0, v0}, Lcom/android/billingclient/api/h;->M(Lcom/android/billingclient/api/h;Lcom/android/billingclient/api/f;Ls6/j;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
