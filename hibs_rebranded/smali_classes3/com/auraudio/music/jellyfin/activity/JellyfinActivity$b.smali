.class public Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/b$F;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/JellyfinActivity;->y3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/jellyfin/activity/JellyfinActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$b;->a:Lcom/auraudio/music/jellyfin/activity/JellyfinActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lb9/y;)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$c;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$c;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$d;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$d;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public c(Ly4/c;)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$e;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$e;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
