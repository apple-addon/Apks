.class public final Lm1/M0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm1/M0$a;,
        Lm1/M0$b;
    }
.end annotation


# instance fields
.field public final a:Lm1/O0;

.field public b:Lm1/P;

.field public final c:Lm1/M0$e;

.field public final d:Lm1/M0$c;

.field public final e:Lm1/M0$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 5
    sget-object v0, Lm1/k0;->a:Lm1/k0;

    invoke-direct {p0, v0}, Lm1/M0;-><init>(Lm1/O0;)V

    return-void
.end method

.method public constructor <init>(Lm1/O0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm1/M0;->a:Lm1/O0;

    .line 2
    new-instance p1, Lm1/M0$e;

    invoke-direct {p1, p0}, Lm1/M0$e;-><init>(Lm1/M0;)V

    iput-object p1, p0, Lm1/M0;->c:Lm1/M0$e;

    .line 3
    new-instance p1, Lm1/M0$c;

    invoke-direct {p1, p0}, Lm1/M0$c;-><init>(Lm1/M0;)V

    iput-object p1, p0, Lm1/M0;->d:Lm1/M0$c;

    .line 4
    new-instance p1, Lm1/M0$d;

    invoke-direct {p1, p0}, Lm1/M0$d;-><init>(Lm1/M0;)V

    iput-object p1, p0, Lm1/M0;->e:Lm1/M0$d;

    return-void
.end method


# virtual methods
.method public final a()Lm1/P;
    .locals 1

    .line 1
    iget-object p0, p0, Lm1/M0;->b:Lm1/P;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "SubcomposeLayoutState is not attached to SubcomposeLayout"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method
