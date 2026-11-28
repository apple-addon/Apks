.class public final LIi/c;
.super LEi/q0;
.source "MusicApp"


# static fields
.field public static final d:LIi/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LIi/c;

    .line 2
    .line 3
    const-string v1, "protected_static"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v1, v2}, LEi/q0;-><init>(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LIi/c;->d:LIi/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final s()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "protected/*protected static*/"

    .line 2
    .line 3
    return-object p0
.end method

.method public final u()LEi/q0;
    .locals 0

    .line 1
    sget-object p0, LEi/p0$g;->d:LEi/p0$g;

    .line 2
    .line 3
    return-object p0
.end method
