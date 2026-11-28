.class public final LU1/g;
.super LU1/D;
.source "MusicApp"


# instance fields
.field public final c:Ljava/lang/Object;

.field public final d:LU1/j$b;

.field public final e:LU1/j$a;

.field public final f:LU1/j$b;

.field public final g:LU1/j$a;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LU1/D;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU1/g;->c:Ljava/lang/Object;

    .line 5
    .line 6
    new-instance v0, LU1/j$b;

    .line 7
    .line 8
    const/4 v1, -0x2

    .line 9
    invoke-direct {v0, p1, v1, p0}, LU1/j$b;-><init>(Ljava/lang/Object;ILU1/D;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LU1/g;->d:LU1/j$b;

    .line 13
    .line 14
    new-instance v0, LU1/j$a;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p1, v1, p0}, LU1/j$a;-><init>(Ljava/lang/Object;ILU1/D;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LU1/g;->e:LU1/j$a;

    .line 21
    .line 22
    new-instance v0, LU1/j$b;

    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    invoke-direct {v0, p1, v1, p0}, LU1/j$b;-><init>(Ljava/lang/Object;ILU1/D;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LU1/g;->f:LU1/j$b;

    .line 29
    .line 30
    new-instance v0, LU1/j$a;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-direct {v0, p1, v1, p0}, LU1/j$a;-><init>(Ljava/lang/Object;ILU1/D;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LU1/g;->g:LU1/j$a;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU1/g;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method
