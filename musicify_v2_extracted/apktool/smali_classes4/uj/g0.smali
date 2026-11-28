.class public abstract Luj/g0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Luj/g0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Luj/g0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Luj/g0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luj/g0;->a:Luj/g0$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public c(LFi/g;)LFi/g;
    .locals 0

    .line 1
    const-string p0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public abstract d(Luj/z;)Luj/d0;
.end method

.method public e()Z
    .locals 0

    .line 1
    instance-of p0, p0, Luj/g0$a;

    .line 2
    .line 3
    return p0
.end method

.method public f(Luj/z;Luj/p0;)Luj/z;
    .locals 0

    .line 1
    const-string p0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "position"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method
