.class public LH7/n$c;
.super LH7/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH7/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public r:LI7/b;

.field public s:LH7/i;

.field public t:I


# direct methods
.method public constructor <init>(LI7/d;LH7/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LH7/n;-><init>(LI7/d;LH7/n$a;)V

    .line 3
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    iput-object v0, p0, LH7/n;->e:Ljava/lang/Class;

    .line 4
    iput-object p2, p0, LH7/n;->f:LH7/k;

    .line 5
    iput-object p2, p0, LH7/n$c;->s:LH7/i;

    .line 6
    instance-of p1, p1, LI7/b;

    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, LH7/n;->b:LI7/d;

    check-cast p1, LI7/b;

    iput-object p1, p0, LH7/n$c;->r:LI7/b;

    :cond_0
    return-void
.end method

.method public varargs constructor <init>(LI7/d;[I)V
    .locals 1

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, v0}, LH7/n;-><init>(LI7/d;LH7/n$a;)V

    .line 10
    invoke-virtual {p0, p2}, LH7/n$c;->t([I)V

    .line 11
    instance-of p1, p1, LI7/b;

    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, LH7/n;->b:LI7/d;

    check-cast p1, LI7/b;

    iput-object p1, p0, LH7/n$c;->r:LI7/b;

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LH7/i;)V
    .locals 1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p0, p1, v0}, LH7/n;-><init>(Ljava/lang/String;LH7/n$a;)V

    .line 15
    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    iput-object p1, p0, LH7/n;->e:Ljava/lang/Class;

    .line 16
    iput-object p2, p0, LH7/n;->f:LH7/k;

    .line 17
    iput-object p2, p0, LH7/n$c;->s:LH7/i;

    return-void
.end method

.method public varargs constructor <init>(Ljava/lang/String;[I)V
    .locals 1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p0, p1, v0}, LH7/n;-><init>(Ljava/lang/String;LH7/n$a;)V

    .line 20
    invoke-virtual {p0, p2}, LH7/n$c;->t([I)V

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Class;)V
    .locals 1

    .line 1
    iget-object v0, p0, LH7/n;->b:LI7/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1}, LH7/n;->A(Ljava/lang/Class;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public G()LH7/n$c;
    .locals 2

    .line 1
    invoke-super {p0}, LH7/n;->b()LH7/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LH7/n$c;

    .line 6
    .line 7
    iget-object v1, v0, LH7/n;->f:LH7/k;

    .line 8
    .line 9
    check-cast v1, LH7/i;

    .line 10
    .line 11
    iput-object v1, v0, LH7/n$c;->s:LH7/i;

    .line 12
    .line 13
    return-object v0
.end method

.method public a(F)V
    .locals 1

    .line 1
    iget-object v0, p0, LH7/n$c;->s:LH7/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LH7/i;->i(F)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, LH7/n$c;->t:I

    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic b()LH7/n;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/n$c;->G()LH7/n$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LH7/n$c;->t:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LH7/n$c;->G()LH7/n$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q(Ljava/lang/Object;)V
    .locals 4

    .line 1
    const-string v0, "PropertyValuesHolder"

    .line 2
    .line 3
    iget-object v1, p0, LH7/n$c;->r:LI7/b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v0, p0, LH7/n$c;->t:I

    .line 8
    .line 9
    invoke-virtual {v1, p1, v0}, LI7/b;->h(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v1, p0, LH7/n;->b:LI7/d;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget v0, p0, LH7/n$c;->t:I

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v1, p1, v0}, LI7/d;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v1, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    :try_start_0
    iget-object v1, p0, LH7/n;->h:[Ljava/lang/Object;

    .line 32
    .line 33
    iget v2, p0, LH7/n$c;->t:I

    .line 34
    .line 35
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/4 v3, 0x0

    .line 40
    aput-object v2, v1, v3

    .line 41
    .line 42
    iget-object v1, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 43
    .line 44
    iget-object v2, p0, LH7/n;->h:[Ljava/lang/Object;

    .line 45
    .line 46
    invoke-virtual {v1, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_0

    .line 52
    :catch_1
    move-exception p1

    .line 53
    goto :goto_1

    .line 54
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_2
    return-void
.end method

.method public varargs t([I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LH7/n;->t([I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LH7/n;->f:LH7/k;

    .line 5
    .line 6
    check-cast p1, LH7/i;

    .line 7
    .line 8
    iput-object p1, p0, LH7/n$c;->s:LH7/i;

    .line 9
    .line 10
    return-void
.end method
