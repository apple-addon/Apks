.class public final Lx0/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:Lw0/i6;


# direct methods
.method public constructor <init>(Lw0/i6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/C;->a:Lw0/i6;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object p0, p0, Lx0/C;->a:Lw0/i6;

    .line 2
    .line 3
    iget-object p0, p0, Lw0/i6;->c:LNj/l;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
