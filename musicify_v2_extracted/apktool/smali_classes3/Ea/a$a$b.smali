.class public final LEa/a$a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEa/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LEa/a$a;->a(Lcom/apple/android/music/model/CollectionItemView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/t;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LEa/a$a$b;->a:Landroidx/fragment/app/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LEa/a$a$b;->a:Landroidx/fragment/app/t;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/16 v1, 0x18

    .line 7
    .line 8
    invoke-static {v0, v1, p0, p1, v0}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
