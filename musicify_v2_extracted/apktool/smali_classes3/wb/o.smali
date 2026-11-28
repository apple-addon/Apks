.class public final Lwb/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/o$a;
    }
.end annotation


# instance fields
.field public a:Z


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-boolean p0, p0, Lwb/o;->a:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Ljb/i;->a:Ljb/i;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljb/i;->a()V

    .line 11
    .line 12
    .line 13
    :cond_0
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 14
    .line 15
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->InvalidateURLBags:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
