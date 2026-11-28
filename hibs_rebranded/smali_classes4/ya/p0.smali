.class public final Lya/p0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 1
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
    invoke-interface {v0, p1}, Lja/y;->a(Lja/v;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
