.class public final synthetic Lkb/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/d;


# instance fields
.field public final synthetic a:LNj/J0;


# direct methods
.method public synthetic constructor <init>(LNj/J0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkb/i;->a:LNj/J0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 1

    .line 1
    iget-object p0, p0, Lkb/i;->a:LNj/J0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
