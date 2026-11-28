.class public final Lo1/c$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln1/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ln1/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo1/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LTc/D;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/D<",
            "Ln1/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo1/c;LTc/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/c<",
            "TT;>;",
            "LTc/D<",
            "-",
            "Ln1/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo1/c$a$b;->a:Lo1/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/c$a$b;->b:LTc/D;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo1/c$a$b;->a:Lo1/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lo1/c;->e(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    new-instance p1, Ln1/b$b;

    .line 10
    .line 11
    iget-object v0, p0, Lo1/c$a$b;->a:Lo1/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Lo1/c;->b()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-direct {p1, v0}, Ln1/b$b;-><init>(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object p1, Ln1/b$a;->a:Ln1/b$a;

    .line 22
    .line 23
    :goto_0
    iget-object v0, p0, Lo1/c$a$b;->b:LTc/D;

    .line 24
    .line 25
    invoke-interface {v0}, LTc/D;->a()LTc/G;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0, p1}, LTc/G;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    return-void
.end method
