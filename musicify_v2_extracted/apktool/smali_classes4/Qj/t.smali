.class public final synthetic LQj/t;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LK/o;

.field public static final b:LQj/s;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/o;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LK/o;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LQj/t;->a:LK/o;

    .line 8
    .line 9
    new-instance v0, LQj/s;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, LQj/s;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LQj/t;->b:LQj/s;

    .line 16
    .line 17
    return-void
.end method

.method public static final a(LQj/g;Loi/l;Loi/p;)LQj/e;
    .locals 2

    .line 1
    instance-of v0, p0, LQj/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LQj/e;

    .line 7
    .line 8
    iget-object v1, v0, LQj/e;->b:Loi/l;

    .line 9
    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, LQj/e;->c:Loi/p;

    .line 13
    .line 14
    if-ne v0, p2, :cond_0

    .line 15
    .line 16
    check-cast p0, LQj/e;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance v0, LQj/e;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1, p2}, LQj/e;-><init>(LQj/g;Loi/l;Loi/p;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
