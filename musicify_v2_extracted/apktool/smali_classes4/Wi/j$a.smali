.class public abstract LWi/j$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LWi/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LWi/j;


# direct methods
.method public constructor <init>(LWi/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/j$a;->a:LWi/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Ldj/f;Lij/f;)V
    .locals 2

    .line 1
    new-instance v0, Lij/t;

    .line 2
    .line 3
    new-instance v1, Lij/t$a$b;

    .line 4
    .line 5
    invoke-direct {v1, p2}, Lij/t$a$b;-><init>(Lij/f;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    check-cast p0, LWi/k;

    .line 12
    .line 13
    iget-object p0, p0, LWi/k;->b:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final c(Ldj/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LWi/j$a;->a:LWi/j;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LWi/j;->t(LWi/j;Ldj/f;Ljava/lang/Object;)Lij/g;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p0, LWi/k;

    .line 8
    .line 9
    iget-object p0, p0, LWi/k;->b:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final d(Ldj/f;Ldj/b;Ldj/f;)V
    .locals 1

    .line 1
    new-instance v0, Lij/j;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, Lij/j;-><init>(Ldj/b;Ldj/f;)V

    .line 4
    .line 5
    .line 6
    check-cast p0, LWi/k;

    .line 7
    .line 8
    iget-object p0, p0, LWi/k;->b:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final e(Ldj/b;Ldj/f;)LWi/u$a;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LEi/b0;->a:LEi/b0$a;

    .line 7
    .line 8
    iget-object v2, p0, LWi/j$a;->a:LWi/j;

    .line 9
    .line 10
    invoke-virtual {v2, p1, v1, v0}, LWi/j;->p(Ldj/b;LEi/b0;Ljava/util/List;)LWi/k;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v1, LWi/j$a$a;

    .line 15
    .line 16
    invoke-direct {v1, p1, p0, p2, v0}, LWi/j$a$a;-><init>(LWi/k;LWi/j$a;Ldj/f;Ljava/util/ArrayList;)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method

.method public final f(Ldj/f;)LWi/u$b;
    .locals 2

    .line 1
    new-instance v0, LWi/j$a$b;

    .line 2
    .line 3
    iget-object v1, p0, LWi/j$a;->a:LWi/j;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p0}, LWi/j$a$b;-><init>(LWi/j;Ldj/f;LWi/j$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
