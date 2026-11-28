.class public final Lya/S;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/f;
.implements Lua/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/S$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lua/f<",
        "TT;>;",
        "Lua/c<",
        "Ljava/lang/Boolean;",
        ">;"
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
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/S;->a:Lja/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/S;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/S$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lya/S$a;-><init>(Lja/N;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c()Lja/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/s<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/Q;

    .line 2
    .line 3
    iget-object v1, p0, Lya/S;->a:Lja/y;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lya/Q;-><init>(Lja/y;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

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
    iget-object v0, p0, Lya/S;->a:Lja/y;

    .line 2
    .line 3
    return-object v0
.end method
