.class public final Lye/b;
.super LJe/W;
.source "MusicApp"


# instance fields
.field public final synthetic f:LVe/l;


# direct methods
.method public constructor <init>(LVe/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lye/b;->f:LVe/l;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p1, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppCallbacks"

    .line 7
    .line 8
    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
