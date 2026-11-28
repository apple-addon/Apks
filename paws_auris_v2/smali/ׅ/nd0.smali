.class public final Lׅ/nd0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic В:Lׅ/od0;


# direct methods
.method public constructor <init>(Lׅ/od0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/nd0;->В:Lׅ/od0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    new-instance p1, Lׅ/md0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Lׅ/nd0;->В:Lׅ/od0;

    .line 5
    .line 6
    invoke-direct {p1, v1, v0}, Lׅ/md0;-><init>(Lׅ/od0;I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v1, p1}, Lׅ/od0;->В(Lׅ/od0;Lkotlin/jvm/functions/Function0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onNullBinding(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    new-instance p1, Lׅ/md0;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-object v1, p0, Lׅ/nd0;->В:Lׅ/od0;

    .line 5
    .line 6
    invoke-direct {p1, v1, v0}, Lׅ/md0;-><init>(Lׅ/od0;I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v1, p1}, Lׅ/od0;->В(Lׅ/od0;Lkotlin/jvm/functions/Function0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    new-instance p1, Lׅ/yb0;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    iget-object v1, p0, Lׅ/nd0;->В:Lׅ/od0;

    .line 5
    .line 6
    invoke-direct {p1, p2, v0, v1}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v1, p1}, Lׅ/od0;->В(Lׅ/od0;Lkotlin/jvm/functions/Function0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    new-instance p1, Lׅ/md0;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    iget-object v1, p0, Lׅ/nd0;->В:Lׅ/od0;

    .line 5
    .line 6
    invoke-direct {p1, v1, v0}, Lׅ/md0;-><init>(Lׅ/od0;I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v1, p1}, Lׅ/od0;->В(Lׅ/od0;Lkotlin/jvm/functions/Function0;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
