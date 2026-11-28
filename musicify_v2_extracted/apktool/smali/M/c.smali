.class public final LM/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ln1/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln1/h<",
            "LM/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ln1/h;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Ln1/c;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, LM/c;->a:Ln1/h;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Ln1/f;)LM/a;
    .locals 1

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LM/c;->a:Ln1/h;

    .line 10
    .line 11
    invoke-interface {p0, v0}, Ln1/f;->K1(Ln1/h;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LM/a;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method
