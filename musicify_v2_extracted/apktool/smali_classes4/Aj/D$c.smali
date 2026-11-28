.class public final LAj/D$c;
.super LAj/D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAj/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final b:LAj/D$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LAj/D$c;

    .line 2
    .line 3
    const-string v1, "must have no value parameters"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LAj/D;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LAj/D$c;->b:LAj/D$c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(LPi/e;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LHi/D;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
