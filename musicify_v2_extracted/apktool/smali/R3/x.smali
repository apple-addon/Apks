.class public final synthetic LR3/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:LR3/z$a;

.field public final synthetic b:LR3/q;

.field public final synthetic c:LR3/t;

.field public final synthetic d:Ljava/io/IOException;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(LR3/z$a;LR3/q;LR3/t;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/x;->a:LR3/z$a;

    .line 5
    .line 6
    iput-object p2, p0, LR3/x;->b:LR3/q;

    .line 7
    .line 8
    iput-object p3, p0, LR3/x;->c:LR3/t;

    .line 9
    .line 10
    iput-object p4, p0, LR3/x;->d:Ljava/io/IOException;

    .line 11
    .line 12
    iput-boolean p5, p0, LR3/x;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LR3/z;

    .line 3
    .line 4
    iget-object p1, p0, LR3/x;->a:LR3/z$a;

    .line 5
    .line 6
    iget v1, p1, LR3/z$a;->a:I

    .line 7
    .line 8
    iget-object v3, p0, LR3/x;->b:LR3/q;

    .line 9
    .line 10
    iget-object v4, p0, LR3/x;->c:LR3/t;

    .line 11
    .line 12
    iget-object v5, p0, LR3/x;->d:Ljava/io/IOException;

    .line 13
    .line 14
    iget-boolean v6, p0, LR3/x;->e:Z

    .line 15
    .line 16
    iget-object v2, p1, LR3/z$a;->b:LR3/v$b;

    .line 17
    .line 18
    invoke-interface/range {v0 .. v6}, LR3/z;->u(ILR3/v$b;LR3/q;LR3/t;Ljava/io/IOException;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
