.class public final LH/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LM0/q;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:LH/r;


# direct methods
.method public constructor <init>(LM0/q;Ljava/lang/Object;LH/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/h;->a:LM0/q;

    .line 5
    .line 6
    iput-object p2, p0, LH/h;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LH/h;->c:LH/r;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, LH/h;->a:LM0/q;

    .line 2
    .line 3
    iget-object v1, p0, LH/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LH/h;->c:LH/r;

    .line 9
    .line 10
    iget-object p0, p0, LH/r;->e:LF/K;

    .line 11
    .line 12
    invoke-virtual {p0, v1}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method
