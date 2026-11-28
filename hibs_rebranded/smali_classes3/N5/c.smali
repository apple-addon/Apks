.class public LN5/c;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static a(Landroid/view/View;)Lja/B;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            ")",
            "Lja/B<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/j;
    .end annotation

    .line 1
    const-string v0, "view == null"

    .line 2
    .line 3
    invoke-static {p0, v0}, LN5/b;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN5/d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LN5/d;-><init>(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
