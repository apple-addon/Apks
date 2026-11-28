.class public final LI/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LI/C0;

.field public final synthetic b:LI/C0$a;


# direct methods
.method public constructor <init>(LI/C0;LI/C0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/M0;->a:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, LI/M0;->b:LI/C0$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LI/M0;->a:LI/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LI/M0;->b:LI/C0$a;

    .line 7
    .line 8
    iget-object p0, p0, LI/C0$a;->b:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LI/C0$a$a;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, LI/C0$a$a;->a:LI/C0$d;

    .line 19
    .line 20
    iget-object v0, v0, LI/C0;->i:LM0/q;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
