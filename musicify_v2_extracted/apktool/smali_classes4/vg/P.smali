.class public final synthetic Lvg/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lvg/S;

.field public final synthetic b:Lyg/F$e$d;

.field public final synthetic c:Lxg/c;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lvg/S;Lyg/F$e$d;Lxg/c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/P;->a:Lvg/S;

    .line 5
    .line 6
    iput-object p2, p0, Lvg/P;->b:Lyg/F$e$d;

    .line 7
    .line 8
    iput-object p3, p0, Lvg/P;->c:Lxg/c;

    .line 9
    .line 10
    iput-boolean p4, p0, Lvg/P;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lvg/P;->a:Lvg/S;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v1, "FirebaseCrashlytics"

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lvg/P;->c:Lxg/c;

    .line 13
    .line 14
    iget-object v1, v1, Lxg/c;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, v0, Lvg/S;->b:LBg/e;

    .line 17
    .line 18
    iget-object v2, p0, Lvg/P;->b:Lyg/F$e$d;

    .line 19
    .line 20
    iget-boolean p0, p0, Lvg/P;->d:Z

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1, p0}, LBg/e;->d(Lyg/F$e$d;Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
