.class public final LX5/m;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# instance fields
.field public final synthetic a:LX5/n;


# direct methods
.method public constructor <init>(LX5/n;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, LX5/m;->a:LX5/n;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p0, p0, LX5/m;->a:LX5/n;

    .line 2
    .line 3
    iget-object p0, p0, LX5/n;->e:LD1/v;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    const/4 v0, 0x6

    .line 9
    const-string v1, "RealImageLoader"

    .line 10
    .line 11
    invoke-virtual {p0, v1, v0, p1, p2}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
