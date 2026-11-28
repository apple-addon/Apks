.class public abstract Ln4/b;
.super Li4/g;
.source "SourceFile"

# interfaces
.implements Ln4/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ln4/b;",
        ">",
        "Li4/g<",
        "TT;>;",
        "Ln4/i;"
    }
.end annotation


# instance fields
.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Li4/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln4/b;->f:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Li4/g;
    .locals 0

    .line 1
    return-object p0
.end method

.method public bridge synthetic a()Li4/h;
    .locals 1

    .line 2
    invoke-virtual {p0}, Ln4/b;->a()Li4/g;

    move-result-object v0

    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/b;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
