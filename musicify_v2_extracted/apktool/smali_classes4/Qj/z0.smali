.class public final LQj/z0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LUj/y;

.field public static final b:LUj/y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUj/y;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LQj/z0;->a:LUj/y;

    .line 9
    .line 10
    new-instance v0, LUj/y;

    .line 11
    .line 12
    const-string v1, "PENDING"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LQj/z0;->b:LUj/y;

    .line 18
    .line 19
    return-void
.end method

.method public static final a(Ljava/lang/Object;)LQj/y0;
    .locals 1

    .line 1
    new-instance v0, LQj/y0;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, LRj/u;->a:LUj/y;

    .line 6
    .line 7
    :cond_0
    invoke-direct {v0, p0}, LQj/y0;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
