.class public final Lya/P;
.super Lja/c;
.source "SourceFile"

# interfaces
.implements Lua/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/P$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/c;",
        "Lua/c<",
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
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/P;->a:Lja/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lya/P;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/P$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lya/P$a;-><init>(Lja/f;)V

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
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/O;

    .line 2
    .line 3
    iget-object v1, p0, Lya/P;->a:Lja/y;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lya/O;-><init>(Lja/y;)V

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
