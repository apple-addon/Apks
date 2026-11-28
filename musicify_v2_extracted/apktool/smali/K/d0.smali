.class public final LK/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK/I0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK/d0$a;
    }
.end annotation


# static fields
.field public static final a:LK/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LK/d0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK/d0;->a:LK/d0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LQ/k;)Lo1/j;
    .locals 0

    .line 1
    new-instance p0, LK/d0$a;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LK/d0$a;-><init>(LQ/k;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method
