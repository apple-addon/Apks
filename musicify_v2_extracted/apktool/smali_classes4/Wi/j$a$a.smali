.class public final LWi/j$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWi/j$a;->e(Ldj/b;Ldj/f;)LWi/u$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LWi/k;

.field public final synthetic b:LWi/k;

.field public final synthetic c:LWi/j$a;

.field public final synthetic d:Ldj/f;

.field public final synthetic e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LFi/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LWi/k;LWi/j$a;Ldj/f;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/j$a$a;->b:LWi/k;

    .line 5
    .line 6
    iput-object p2, p0, LWi/j$a$a;->c:LWi/j$a;

    .line 7
    .line 8
    iput-object p3, p0, LWi/j$a$a;->d:Ldj/f;

    .line 9
    .line 10
    iput-object p4, p0, LWi/j$a$a;->e:Ljava/util/ArrayList;

    .line 11
    .line 12
    iput-object p1, p0, LWi/j$a$a;->a:LWi/k;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LWi/j$a$a;->b:LWi/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LWi/k;->a()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lij/a;

    .line 7
    .line 8
    iget-object v1, p0, LWi/j$a$a;->e:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-static {v1}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LFi/b;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Lij/a;-><init>(LFi/b;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LWi/j$a$a;->d:Ldj/f;

    .line 20
    .line 21
    iget-object p0, p0, LWi/j$a$a;->c:LWi/j$a;

    .line 22
    .line 23
    check-cast p0, LWi/k;

    .line 24
    .line 25
    iget-object p0, p0, LWi/k;->b:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final b(Ldj/f;Lij/f;)V
    .locals 0

    .line 1
    iget-object p0, p0, LWi/j$a$a;->a:LWi/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LWi/j$a;->b(Ldj/f;Lij/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Ldj/f;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LWi/j$a$a;->a:LWi/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LWi/j$a;->c(Ldj/f;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Ldj/f;Ldj/b;Ldj/f;)V
    .locals 0

    .line 1
    iget-object p0, p0, LWi/j$a$a;->a:LWi/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LWi/j$a;->d(Ldj/f;Ldj/b;Ldj/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(Ldj/b;Ldj/f;)LWi/u$a;
    .locals 0

    .line 1
    iget-object p0, p0, LWi/j$a$a;->a:LWi/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LWi/j$a;->e(Ldj/b;Ldj/f;)LWi/u$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final f(Ldj/f;)LWi/u$b;
    .locals 0

    .line 1
    iget-object p0, p0, LWi/j$a$a;->a:LWi/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LWi/j$a;->f(Ldj/f;)LWi/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
