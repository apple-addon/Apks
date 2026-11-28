.class public final Lya/J;
.super Lja/s;
.source "SourceFile"

# interfaces
.implements Lua/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/J$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/s<",
        "TT;>;",
        "Lua/e;"
    }
.end annotation


# instance fields
.field public final a:Lja/i;


# direct methods
.method public constructor <init>(Lja/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/J;->a:Lja/i;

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
    iget-object v0, p0, Lya/J;->a:Lja/i;

    .line 2
    .line 3
    new-instance v1, Lya/J$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lya/J$a;-><init>(Lja/v;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/i;->a(Lja/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public source()Lja/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lya/J;->a:Lja/i;

    .line 2
    .line 3
    return-object v0
.end method
