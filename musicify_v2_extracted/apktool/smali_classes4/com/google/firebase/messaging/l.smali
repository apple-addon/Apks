.class public final synthetic Lcom/google/firebase/messaging/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/b;


# instance fields
.field public final synthetic a:Lcom/google/firebase/messaging/GmsRpc;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/messaging/GmsRpc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/messaging/l;->a:Lcom/google/firebase/messaging/GmsRpc;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LVe/k;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/messaging/l;->a:Lcom/google/firebase/messaging/GmsRpc;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/google/firebase/messaging/GmsRpc;->a(Lcom/google/firebase/messaging/GmsRpc;LVe/k;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
