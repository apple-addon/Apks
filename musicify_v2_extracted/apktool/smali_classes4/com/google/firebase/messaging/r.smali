.class public final synthetic Lcom/google/firebase/messaging/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final synthetic a:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/messaging/r;->a:Landroid/content/Intent;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(LVe/k;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/messaging/r;->a:Landroid/content/Intent;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/google/firebase/messaging/WakeLockHolder;->a(Landroid/content/Intent;LVe/k;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
