.class public final Lya/f0;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/f0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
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

.field public final b:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lja/Q<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/f0;->a:Lja/y;

    .line 5
    .line 6
    iput-object p2, p0, Lya/f0;->b:Lja/Q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/f0;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/f0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lya/f0;->b:Lja/Q;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lya/f0$a;-><init>(Lja/N;Lja/Q;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 11
    .line 12
    .line 13
    return-void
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
    iget-object v0, p0, Lya/f0;->a:Lja/y;

    .line 2
    .line 3
    return-object v0
.end method
