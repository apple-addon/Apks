.class public final Lya/e0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/e0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lja/y<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/e0;->b:Lja/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/a;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/e0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lya/e0;->b:Lja/y;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lya/e0$a;-><init>(Lja/v;Lja/y;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
