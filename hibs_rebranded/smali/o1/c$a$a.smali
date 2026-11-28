.class public final Lo1/c$a$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/a;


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
        "Lzc/N;",
        "Lyc/a<",
        "Lac/T0;",
        ">;"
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

.field public final synthetic b:Lo1/c$a$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo1/c$a$b;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo1/c;Lo1/c$a$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/c<",
            "TT;>;",
            "Lo1/c$a$b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo1/c$a$a;->a:Lo1/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/c$a$a;->b:Lo1/c$a$b;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo1/c$a$a;->invoke()V

    sget-object v0, Lac/T0;->a:Lac/T0;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lo1/c$a$a;->a:Lo1/c;

    invoke-static {v0}, Lo1/c;->a(Lo1/c;)Lp1/g;

    move-result-object v0

    iget-object v1, p0, Lo1/c$a$a;->b:Lo1/c$a$b;

    invoke-virtual {v0, v1}, Lp1/g;->g(Ln1/a;)V

    return-void
.end method
