.class public final synthetic LR3/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:LR3/z$a;

.field public final synthetic b:LR3/v$b;

.field public final synthetic c:LR3/t;


# direct methods
.method public synthetic constructor <init>(LR3/z$a;LR3/v$b;LR3/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/y;->a:LR3/z$a;

    .line 5
    .line 6
    iput-object p2, p0, LR3/y;->b:LR3/v$b;

    .line 7
    .line 8
    iput-object p3, p0, LR3/y;->c:LR3/t;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LR3/z;

    .line 2
    .line 3
    iget-object v0, p0, LR3/y;->a:LR3/z$a;

    .line 4
    .line 5
    iget v0, v0, LR3/z$a;->a:I

    .line 6
    .line 7
    iget-object v1, p0, LR3/y;->c:LR3/t;

    .line 8
    .line 9
    iget-object p0, p0, LR3/y;->b:LR3/v$b;

    .line 10
    .line 11
    invoke-interface {p1, v0, p0, v1}, LR3/z;->j(ILR3/v$b;LR3/t;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
