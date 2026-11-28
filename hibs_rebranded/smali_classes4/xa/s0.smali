.class public final Lxa/s0;
.super Lja/c;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/s0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/c;",
        "Lua/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/l<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/s0;->a:Lja/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lxa/s0;->a:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/s0$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lxa/s0$a;-><init>(Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public d()Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/r0;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/s0;->a:Lja/l;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lxa/r0;-><init>(Lja/l;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method
