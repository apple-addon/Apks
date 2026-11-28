.class public final Lea/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/e0$c;


# instance fields
.field public final a:LM0/k;


# direct methods
.method public constructor <init>(LM0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lea/b;->a:LM0/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/lifecycle/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/b0;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 2
    .line 3
    iget-object p0, p0, Lea/b;->a:LM0/k;

    .line 4
    .line 5
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;-><init>(Lea/d;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
