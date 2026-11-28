.class public Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/b$F;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;->E3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$c;->a:Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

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
    new-instance v0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$d;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$d;-><init>()V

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
    new-instance v0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$e;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$e;-><init>()V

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
    new-instance v0, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$f;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity$f;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
