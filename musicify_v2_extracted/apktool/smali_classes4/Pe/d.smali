.class public final synthetic LPe/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/b;
.implements LVe/h;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LVe/l;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LPe/d;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPe/d;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(LVe/k;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p1}, LVe/k;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, LPe/d;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LVe/l;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 32
    .line 33
    return-object p0
.end method

.method public onCanceled()V
    .locals 0

    .line 1
    iget-object p0, p0, LPe/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LVe/l;

    .line 4
    .line 5
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 6
    .line 7
    invoke-virtual {p0}, LVe/F;->u()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
