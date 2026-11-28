.class public final Lp0/a0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LSa/A;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, LSa/A;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lp0/a0;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Lp0/Z;J)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lp0/Z;->d()LF/q;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, LF/q;->a(J)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method
