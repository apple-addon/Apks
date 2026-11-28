.class public final LF5/h;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lde/f;"
    }
.end annotation


# instance fields
.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/String;

.field public final d:LF5/i;

.field public final e:LF5/a;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LF5/i;LF5/a;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "verificationMode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LF5/h;->b:Ljava/lang/Object;

    .line 16
    .line 17
    const-string p1, "e"

    .line 18
    .line 19
    iput-object p1, p0, LF5/h;->c:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, LF5/h;->d:LF5/i;

    .line 22
    .line 23
    iput-object p3, p0, LF5/h;->e:LF5/a;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final F0()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LF5/h;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b1(Ljava/lang/String;Loi/l;)Lde/f;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lde/f;"
        }
    .end annotation

    .line 1
    iget-object v1, p0, LF5/h;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, LF5/g;

    .line 17
    .line 18
    iget-object v2, p0, LF5/h;->c:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v4, p0, LF5/h;->e:LF5/a;

    .line 21
    .line 22
    iget-object v5, p0, LF5/h;->d:LF5/i;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    invoke-direct/range {v0 .. v5}, LF5/g;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;LF5/a;LF5/i;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method
