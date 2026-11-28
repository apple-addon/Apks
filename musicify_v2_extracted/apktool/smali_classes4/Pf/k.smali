.class public final LPf/k;
.super LPf/h;
.source "MusicApp"


# instance fields
.field public final synthetic b:LPf/p;


# direct methods
.method public constructor <init>(LPf/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPf/k;->b:LPf/p;

    .line 2
    .line 3
    invoke-direct {p0}, LPf/h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object p0, p0, LPf/k;->b:LPf/p;

    .line 2
    .line 3
    iget-object v0, p0, LPf/p;->m:LPf/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v1, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v2, p0, LPf/p;->b:LPf/g;

    .line 11
    .line 12
    const-string v3, "Unbind from service."

    .line 13
    .line 14
    invoke-virtual {v2, v3, v1}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LPf/p;->l:LPf/o;

    .line 18
    .line 19
    iget-object v2, p0, LPf/p;->a:Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 22
    .line 23
    .line 24
    iput-boolean v0, p0, LPf/p;->g:Z

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, LPf/p;->m:LPf/e;

    .line 28
    .line 29
    iput-object v0, p0, LPf/p;->l:LPf/o;

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, LPf/p;->b()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
