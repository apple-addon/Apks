.class public final LAj/n$a;
.super LAj/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAj/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:LAj/n$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LAj/n$a;

    .line 2
    .line 3
    const-string v1, "must be a member function"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LAj/n;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LAj/n$a;->b:LAj/n$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(LPi/e;)Z
    .locals 0

    .line 1
    iget-object p0, p1, LHi/D;->k:LEi/X;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
