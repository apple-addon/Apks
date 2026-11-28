.class public final synthetic Lcom/google/firebase/messaging/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/b;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/content/Intent;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/content/Intent;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/messaging/c;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/firebase/messaging/c;->b:Landroid/content/Intent;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/google/firebase/messaging/c;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c(LVe/k;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/messaging/c;->b:Landroid/content/Intent;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/google/firebase/messaging/c;->c:Z

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/firebase/messaging/c;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p0, v0, v1, p1}, Lcom/google/firebase/messaging/FcmBroadcastProcessor;->a(Landroid/content/Context;Landroid/content/Intent;ZLVe/k;)LVe/k;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
