.class public final synthetic LI3/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:LC3/t;


# direct methods
.method public synthetic constructor <init>(LC3/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/T;->a:LC3/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/T;->a:LC3/t;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
