.class public abstract LH0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH0/a$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c(Z)V
    .locals 0

    .line 1
    sput-boolean p0, LH0/b;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public static d(Landroidx/lifecycle/y;)LH0/a;
    .locals 2
    .param p0    # Landroidx/lifecycle/y;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/lifecycle/y;",
            ":",
            "Landroidx/lifecycle/f0;",
            ">(TT;)",
            "LH0/a;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, LH0/b;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    check-cast v1, Landroidx/lifecycle/f0;

    .line 5
    .line 6
    invoke-interface {v1}, Landroidx/lifecycle/f0;->getViewModelStore()Landroidx/lifecycle/e0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p0, v1}, LH0/b;-><init>(Landroidx/lifecycle/y;Landroidx/lifecycle/e0;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method


# virtual methods
.method public abstract a(I)V
    .annotation build Lf/L;
    .end annotation
.end method

.method public abstract b(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract e(I)LI0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I)",
            "LI0/c<",
            "TD;>;"
        }
    .end annotation

    .annotation build Lf/Q;
    .end annotation
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract g(ILandroid/os/Bundle;LH0/a$a;)LI0/c;
    .param p2    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # LH0/a$a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "LH0/a$a<",
            "TD;>;)",
            "LI0/c<",
            "TD;>;"
        }
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract h()V
.end method

.method public abstract i(ILandroid/os/Bundle;LH0/a$a;)LI0/c;
    .param p2    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # LH0/a$a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "LH0/a$a<",
            "TD;>;)",
            "LI0/c<",
            "TD;>;"
        }
    .end annotation

    .annotation build Lf/L;
    .end annotation

    .annotation build Lf/O;
    .end annotation
.end method
