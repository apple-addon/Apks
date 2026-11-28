.class public final Lw1/B;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lo1/E;

.field public final b:Lw1/h;

.field public final c:LF/B;

.field public final d:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "Lw1/t;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo1/E;Lw1/h;LF/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw1/B;->a:Lo1/E;

    .line 5
    .line 6
    iput-object p2, p0, Lw1/B;->b:Lw1/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw1/B;->c:LF/B;

    .line 9
    .line 10
    new-instance p1, LF/H;

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    invoke-direct {p1, p2}, LF/H;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lw1/B;->d:LF/H;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lw1/y;
    .locals 4

    .line 1
    new-instance v0, Lw1/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lw1/q;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lw1/y;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    iget-object v3, p0, Lw1/B;->b:Lw1/h;

    .line 10
    .line 11
    iget-object p0, p0, Lw1/B;->a:Lo1/E;

    .line 12
    .line 13
    invoke-direct {v1, v3, v2, p0, v0}, Lw1/y;-><init>(LO0/i$c;ZLo1/E;Lw1/q;)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method
