.class public Ln4/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln4/j;


# instance fields
.field public a:Li4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li4/h<",
            "+",
            "Ln4/m;",
            "+",
            "Li4/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li4/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li4/h<",
            "+",
            "Ln4/m;",
            "+",
            "Li4/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln4/m;->a:Li4/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Li4/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/m;->a:Li4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
