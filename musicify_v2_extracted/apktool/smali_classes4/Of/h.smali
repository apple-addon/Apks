.class public final LOf/h;
.super LPf/f;
.source "MusicApp"


# instance fields
.field public final f:LPf/g;

.field public final g:LVe/l;

.field public final synthetic h:LOf/i;


# direct methods
.method public constructor <init>(LOf/i;LVe/l;)V
    .locals 2

    .line 1
    new-instance v0, LPf/g;

    .line 2
    .line 3
    const-string v1, "OnRequestInstallCallback"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LPf/g;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LOf/h;->h:LOf/i;

    .line 9
    .line 10
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string p1, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback"

    .line 14
    .line 15
    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LOf/h;->f:LPf/g;

    .line 19
    .line 20
    iput-object p2, p0, LOf/h;->g:LVe/l;

    .line 21
    .line 22
    return-void
.end method
