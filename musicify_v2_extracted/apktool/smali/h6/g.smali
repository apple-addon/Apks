.class public final Lh6/g;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lh6/h;


# direct methods
.method public constructor <init>(Lh6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/g;->a:Lh6/h;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAvailable(Landroid/net/Network;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lh6/g;->a:Lh6/h;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p0, p1, v0}, Lh6/h;->a(Lh6/h;Landroid/net/Network;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onLost(Landroid/net/Network;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lh6/g;->a:Lh6/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p0, p1, v0}, Lh6/h;->a(Lh6/h;Landroid/net/Network;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
