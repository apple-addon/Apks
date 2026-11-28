.class public final synthetic Lie/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lie/t;


# direct methods
.method public synthetic constructor <init>(Lie/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lie/r;->a:Lie/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lie/r;->a:Lie/t;

    .line 2
    .line 3
    const-string v0, "Service disconnected"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lie/t;->a(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
