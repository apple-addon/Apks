.class public final synthetic Lcom/google/firebase/messaging/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Z

.field public final synthetic c:LVe/l;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ZLVe/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/messaging/m;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/google/firebase/messaging/m;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/firebase/messaging/m;->c:LVe/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/messaging/m;->c:LVe/l;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/firebase/messaging/m;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/google/firebase/messaging/m;->b:Z

    .line 6
    .line 7
    invoke-static {v1, p0, v0}, Lcom/google/firebase/messaging/ProxyNotificationInitializer;->a(Landroid/content/Context;ZLVe/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
