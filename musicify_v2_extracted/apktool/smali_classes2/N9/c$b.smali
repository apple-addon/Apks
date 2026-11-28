.class public final LN9/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN9/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LNj/l;


# direct methods
.method public constructor <init>(LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN9/c$b;->a:LNj/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onBrowserConnected(LJ4/x;)V
    .locals 1

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LN9/c$b;->a:LNj/l;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LNj/l;->g(Ljava/lang/Object;)LUj/y;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LNj/l;->N(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onConnectionFailed()V
    .locals 1

    .line 1
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LN9/c$b;->a:LNj/l;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, LNj/l;->g(Ljava/lang/Object;)LUj/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LNj/l;->N(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
