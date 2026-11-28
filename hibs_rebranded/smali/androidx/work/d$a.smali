.class public abstract Landroidx/work/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/d$a$c;,
        Landroidx/work/d$a$b;,
        Landroidx/work/d$a$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()Landroidx/work/d$a;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Landroidx/work/d$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/work/d$a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static b(Landroidx/work/b;)Landroidx/work/d$a;
    .locals 1
    .param p0    # Landroidx/work/b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputData"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Landroidx/work/d$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/work/d$a$a;-><init>(Landroidx/work/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static d()Landroidx/work/d$a;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Landroidx/work/d$a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/work/d$a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static e()Landroidx/work/d$a;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Landroidx/work/d$a$c;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/work/d$a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static f(Landroidx/work/b;)Landroidx/work/d$a;
    .locals 1
    .param p0    # Landroidx/work/b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputData"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Landroidx/work/d$a$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/work/d$a$c;-><init>(Landroidx/work/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract c()Landroidx/work/b;
    .annotation build Lf/O;
    .end annotation
.end method
