.class public final LK4/g$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK4/g$c;->binderDied()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LK4/g$c;


# direct methods
.method public constructor <init>(LK4/g$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/g$c$a;->a:LK4/g$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, LK4/g$c$a;->a:LK4/g$c;

    .line 2
    .line 3
    iget-object v0, p0, LK4/g$c;->g:LK4/g;

    .line 4
    .line 5
    iget-object v0, v0, LK4/g;->e:LF/a;

    .line 6
    .line 7
    iget-object p0, p0, LK4/g$c;->e:LK4/g$j;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LK4/g$j;->a:Landroid/os/Messenger;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, p0}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method
