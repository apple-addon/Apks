.class public Li0/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li0/i0$b;,
        Li0/i0$a;
    }
.end annotation


# static fields
.field public static final b:I = -0x1


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation build Lf/Q;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Li0/i0$b;

    invoke-direct {v0, p0}, Li0/i0$b;-><init>(Li0/i0;)V

    iput-object v0, p0, Li0/i0;->a:Ljava/lang/Object;

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Li0/i0$a;

    invoke-direct {v0, p0}, Li0/i0$a;-><init>(Li0/i0;)V

    iput-object v0, p0, Li0/i0;->a:Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Li0/i0;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(ILi0/d0;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .param p2    # Li0/d0;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public b(I)Li0/d0;
    .locals 0
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public c(Ljava/lang/String;I)Ljava/util/List;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Li0/d0;",
            ">;"
        }
    .end annotation

    .annotation build Lf/Q;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public d(I)Li0/d0;
    .locals 0
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public e()Ljava/lang/Object;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Li0/i0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(IILandroid/os/Bundle;)Z
    .locals 0
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
