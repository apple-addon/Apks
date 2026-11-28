.class public final Lya/M;
.super Lja/s;
.source "SourceFile"

# interfaces
.implements Lua/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/M$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
        "TT;>;",
        "Lua/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/M;->a:Lja/Q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/M;->a:Lja/Q;

    .line 2
    .line 3
    new-instance v1, Lya/M$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lya/M$a;-><init>(Lja/v;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/Q;->a(Lja/N;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public source()Lja/Q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/Q<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/M;->a:Lja/Q;

    .line 2
    .line 3
    return-object v0
.end method
