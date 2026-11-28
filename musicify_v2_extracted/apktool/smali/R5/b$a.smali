.class public final LR5/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ5/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR5/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQ5/a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR5/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LPj/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/t<",
            "LQ5/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LR5/c;LPj/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR5/c<",
            "Ljava/lang/Object;",
            ">;",
            "LPj/t<",
            "-",
            "LQ5/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR5/b$a;->a:LR5/c;

    .line 5
    .line 6
    iput-object p2, p0, LR5/b$a;->b:LPj/t;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR5/b$a;->a:LR5/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LR5/c;->d(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    new-instance p1, LQ5/b$b;

    .line 10
    .line 11
    invoke-virtual {v0}, LR5/c;->c()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-direct {p1, v0}, LQ5/b$b;-><init>(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object p1, LQ5/b$a;->a:LQ5/b$a;

    .line 20
    .line 21
    :goto_0
    iget-object p0, p0, LR5/b$a;->b:LPj/t;

    .line 22
    .line 23
    invoke-interface {p0}, LPj/t;->j()LPj/s;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p1}, LPj/i;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-void
.end method
