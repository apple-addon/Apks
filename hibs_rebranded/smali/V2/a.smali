.class public abstract LV2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV2/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LV2/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "LT2/d;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LT2/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/k<",
            "TT;",
            "LT2/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LT2/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/l<",
            "LT2/d;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LV2/a;-><init>(LT2/l;LT2/k;)V

    return-void
.end method

.method public constructor <init>(LT2/l;LT2/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/l<",
            "LT2/d;",
            "Ljava/io/InputStream;",
            ">;",
            "LT2/k<",
            "TT;",
            "LT2/d;",
            ">;)V"
        }
    .end annotation

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LV2/a;->a:LT2/l;

    .line 8
    iput-object p2, p0, LV2/a;->b:LT2/k;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, LV2/a;-><init>(Landroid/content/Context;LT2/k;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LT2/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LT2/k<",
            "TT;",
            "LT2/d;",
            ">;)V"
        }
    .end annotation

    .line 5
    const-class v0, LT2/d;

    const-class v1, Ljava/io/InputStream;

    invoke-static {v0, v1, p1}, LI2/l;->e(Ljava/lang/Class;Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    move-result-object p1

    invoke-direct {p0, p1, p2}, LV2/a;-><init>(LT2/l;LT2/k;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;II)LN2/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)",
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LV2/a;->b:LT2/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, LT2/k;->a(Ljava/lang/Object;II)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LT2/d;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    if-nez v0, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, p3}, LV2/a;->c(Ljava/lang/Object;II)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_1
    new-instance v1, LT2/d;

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2, p3}, LV2/a;->b(Ljava/lang/Object;II)LT2/e;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-direct {v1, v0, v2}, LT2/d;-><init>(Ljava/lang/String;LT2/e;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LV2/a;->b:LT2/k;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3, v1}, LT2/k;->b(Ljava/lang/Object;IILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    move-object v0, v1

    .line 44
    :cond_3
    iget-object p1, p0, LV2/a;->a:LT2/l;

    .line 45
    .line 46
    invoke-interface {p1, v0, p2, p3}, LT2/l;->a(Ljava/lang/Object;II)LN2/c;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public b(Ljava/lang/Object;II)LT2/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)",
            "LT2/e;"
        }
    .end annotation

    .line 1
    sget-object p1, LT2/e;->b:LT2/e;

    .line 2
    .line 3
    return-object p1
.end method

.method public abstract c(Ljava/lang/Object;II)Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)",
            "Ljava/lang/String;"
        }
    .end annotation
.end method
