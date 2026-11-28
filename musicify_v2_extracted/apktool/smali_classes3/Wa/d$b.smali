.class public final LWa/d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ9/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWa/d;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWa/d$b;->a:Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b([Lwc/a;[Lwc/a;)V
    .locals 1

    .line 1
    const-string v0, "localParticipants"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "remoteParticipants"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LWa/d$b;->a:Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
