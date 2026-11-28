.class public LA7/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw7/a<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:Lr7/I;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, LA7/A;->a:I

    .line 3
    iput-object p1, p0, LA7/A;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lr7/I;Ljava/lang/String;I)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p2, p0, LA7/A;->b:Ljava/lang/String;

    .line 6
    iput-object p1, p0, LA7/A;->c:Lr7/I;

    .line 7
    iput p3, p0, LA7/A;->a:I

    return-void
.end method


# virtual methods
.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public a()Ljava/lang/Void;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public b()Lr7/I;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/A;->c:Lr7/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Ls7/d;Ls7/a;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LA7/A;->c:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Lr7/I;->L(Ls7/a;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, LA7/A;->c:Lr7/I;

    .line 7
    .line 8
    invoke-interface {p2, p1}, Lr7/I;->m(Ls7/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public f(Lv7/m;Lr7/L;Ls7/a;)V
    .locals 0

    .line 1
    iget-object p1, p0, LA7/A;->c:Lr7/I;

    .line 2
    .line 3
    invoke-static {p1, p2, p3}, Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LA7/A;->c:Lr7/I;

    .line 7
    .line 8
    invoke-interface {p1}, Lr7/I;->isPaused()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, LA7/A;->c:Lr7/I;

    .line 15
    .line 16
    invoke-interface {p1}, Lr7/I;->resume()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA7/A;->a()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/A;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget v0, p0, LA7/A;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public s(Lr7/I;Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/A;->c:Lr7/I;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lr7/I;->L(Ls7/a;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Ls7/d$a;

    .line 7
    .line 8
    invoke-direct {p2}, Ls7/d$a;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Lr7/I;->m(Ls7/d;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
