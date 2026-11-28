.class public final synthetic LR3/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/r;


# instance fields
.field public final synthetic a:LR3/n$a;

.field public final synthetic b:LF3/f$a;


# direct methods
.method public synthetic constructor <init>(LR3/n$a;LF3/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/m;->a:LR3/n$a;

    .line 5
    .line 6
    iput-object p2, p0, LR3/m;->b:LF3/f$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LR3/G$b;

    .line 2
    .line 3
    iget-object v1, p0, LR3/m;->a:LR3/n$a;

    .line 4
    .line 5
    iget-object v1, v1, LR3/n$a;->a:LZ3/k;

    .line 6
    .line 7
    iget-object p0, p0, LR3/m;->b:LF3/f$a;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, LR3/G$b;-><init>(LF3/f$a;LZ3/k;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
