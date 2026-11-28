.class public abstract Ln4/c;
.super Li4/c;
.source "SourceFile"

# interfaces
.implements Ln4/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ln4/c;",
        ">",
        "Li4/c<",
        "TT;>;",
        "Ln4/j;"
    }
.end annotation


# instance fields
.field public d:Lo4/f;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Li4/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Li4/h;
    .locals 0

    .line 1
    return-object p0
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

.method public setOnStateClickListener(Lo4/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln4/c;->d:Lo4/f;

    .line 2
    .line 3
    return-void
.end method

.method public u()Lo4/f;
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/c;->d:Lo4/f;

    .line 2
    .line 3
    return-object v0
.end method
