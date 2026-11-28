.class public LH0/b$c;
.super Landroidx/lifecycle/Z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# static fields
.field public static final f:Landroidx/lifecycle/b0$b;


# instance fields
.field public d:Lw/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw/j<",
            "LH0/b$a;",
            ">;"
        }
    .end annotation
.end field

.field public e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH0/b$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LH0/b$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH0/b$c;->f:Landroidx/lifecycle/b0$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lw/j;

    .line 5
    .line 6
    invoke-direct {v0}, Lw/j;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LH0/b$c;->e:Z

    .line 13
    .line 14
    return-void
.end method

.method public static i(Landroidx/lifecycle/e0;)LH0/b$c;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Landroidx/lifecycle/b0;

    .line 2
    .line 3
    sget-object v1, LH0/b$c;->f:Landroidx/lifecycle/b0$b;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroidx/lifecycle/b0;-><init>(Landroidx/lifecycle/e0;Landroidx/lifecycle/b0$b;)V

    .line 6
    .line 7
    .line 8
    const-class p0, LH0/b$c;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroidx/lifecycle/b0;->a(Ljava/lang/Class;)Landroidx/lifecycle/Z;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LH0/b$c;

    .line 15
    .line 16
    return-object p0
.end method


# virtual methods
.method public e()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/Z;->e()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 5
    .line 6
    invoke-virtual {v0}, Lw/j;->y()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, LH0/b$c;->d:Lw/j;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Lw/j;->z(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LH0/b$a;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v2, v3}, LH0/b$a;->s(Z)LI0/c;

    .line 23
    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 29
    .line 30
    invoke-virtual {v0}, Lw/j;->b()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public g(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "Loaders:"

    .line 13
    .line 14
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "    "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    :goto_0
    iget-object v2, p0, LH0/b$c;->d:Lw/j;

    .line 36
    .line 37
    invoke-virtual {v2}, Lw/j;->y()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ge v1, v2, :cond_0

    .line 42
    .line 43
    iget-object v2, p0, LH0/b$c;->d:Lw/j;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Lw/j;->z(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, LH0/b$a;

    .line 50
    .line 51
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "  #"

    .line 55
    .line 56
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v3, p0, LH0/b$c;->d:Lw/j;

    .line 60
    .line 61
    invoke-virtual {v3, v1}, Lw/j;->m(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(I)V

    .line 66
    .line 67
    .line 68
    const-string v3, ": "

    .line 69
    .line 70
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, LH0/b$a;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v0, p2, p3, p4}, LH0/b$a;->t(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v1, v1, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    return-void
.end method

.method public h()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LH0/b$c;->e:Z

    .line 3
    .line 4
    return-void
.end method

.method public j(I)LH0/b$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I)",
            "LH0/b$a<",
            "TD;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw/j;->h(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LH0/b$a;

    .line 8
    .line 9
    return-object p1
.end method

.method public k()Z
    .locals 4

    .line 1
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    iget-object v3, p0, LH0/b$c;->d:Lw/j;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Lw/j;->z(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, LH0/b$a;

    .line 18
    .line 19
    invoke-virtual {v3}, LH0/b$a;->v()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v1
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LH0/b$c;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public m()V
    .locals 3

    .line 1
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, LH0/b$c;->d:Lw/j;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lw/j;->z(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, LH0/b$a;

    .line 17
    .line 18
    invoke-virtual {v2}, LH0/b$a;->w()V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public n(ILH0/b$a;)V
    .locals 1
    .param p2    # LH0/b$a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lw/j;->n(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/b$c;->d:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw/j;->r(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LH0/b$c;->e:Z

    .line 3
    .line 4
    return-void
.end method
