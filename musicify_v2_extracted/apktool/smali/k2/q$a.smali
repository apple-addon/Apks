.class public final Lk2/q$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk2/q$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroid/app/Notification;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/app/Notification;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk2/q$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lk2/q$a;->b:Landroid/app/Notification;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lc/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk2/q$a;->b:Landroid/app/Notification;

    .line 2
    .line 3
    iget-object p0, p0, Lk2/q$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p1, p0, v0}, Lc/a;->V0(Ljava/lang/String;Landroid/app/Notification;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "NotifyTask[packageName:"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lk2/q$a;->a:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, ", id:41251, tag:null]"

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
