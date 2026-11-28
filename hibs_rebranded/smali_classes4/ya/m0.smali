.class public final Lya/m0;
.super Lja/B;
.source "SourceFile"

# interfaces
.implements Lua/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/m0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/B<",
        "TT;>;",
        "Lua/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "TT;>;"
        }
    .end annotation
.end field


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
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/m0;->a:Lja/y;

    .line 5
    .line 6
    return-void
.end method

.method public static d(Lja/I;)Lja/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/I<",
            "-TT;>;)",
            "Lja/v<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/m0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lya/m0$a;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public source()Lja/y;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/y<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/m0;->a:Lja/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public subscribeActual(Lja/I;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/m0;->a:Lja/y;

    .line 2
    .line 3
    invoke-static {p1}, Lya/m0;->d(Lja/I;)Lja/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lja/y;->a(Lja/v;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
