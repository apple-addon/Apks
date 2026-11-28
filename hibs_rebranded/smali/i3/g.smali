.class public Li3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li3/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li3/g$b;,
        Li3/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Li3/d<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:Li3/f$a;

.field public b:Li3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/c<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 2
    new-instance v0, Li3/g$b;

    invoke-direct {v0, p1, p2}, Li3/g$b;-><init>(Landroid/content/Context;I)V

    invoke-direct {p0, v0}, Li3/g;-><init>(Li3/f$a;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    new-instance v0, Li3/g$a;

    invoke-direct {v0, p1}, Li3/g$a;-><init>(Landroid/view/animation/Animation;)V

    invoke-direct {p0, v0}, Li3/g;-><init>(Li3/f$a;)V

    return-void
.end method

.method public constructor <init>(Li3/f$a;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Li3/g;->a:Li3/f$a;

    return-void
.end method


# virtual methods
.method public a(ZZ)Li3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Li3/c<",
            "TR;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_2

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Li3/g;->b:Li3/c;

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    new-instance p1, Li3/f;

    .line 11
    .line 12
    iget-object p2, p0, Li3/g;->a:Li3/f$a;

    .line 13
    .line 14
    invoke-direct {p1, p2}, Li3/f;-><init>(Li3/f$a;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Li3/g;->b:Li3/c;

    .line 18
    .line 19
    :cond_1
    iget-object p1, p0, Li3/g;->b:Li3/c;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_2
    :goto_0
    invoke-static {}, Li3/e;->c()Li3/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
