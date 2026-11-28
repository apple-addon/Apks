.class public final LZ2/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX2/k;


# instance fields
.field public a:LX2/s;

.field public b:Lm3/c;

.field public c:Lm3/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LX2/s$a;->a:LX2/s$a;

    .line 5
    .line 6
    iput-object v0, p0, LZ2/P;->a:LX2/s;

    .line 7
    .line 8
    sget-object v0, LZ2/W0;->a:Lm3/c;

    .line 9
    .line 10
    iput-object v0, p0, LZ2/P;->b:Lm3/c;

    .line 11
    .line 12
    sget-object v0, LZ2/W0;->b:Lm3/c;

    .line 13
    .line 14
    iput-object v0, p0, LZ2/P;->c:Lm3/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()LX2/s;
    .locals 0

    .line 1
    iget-object p0, p0, LZ2/P;->a:LX2/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LX2/k;
    .locals 2

    .line 1
    new-instance v0, LZ2/P;

    .line 2
    .line 3
    invoke-direct {v0}, LZ2/P;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LZ2/P;->a:LX2/s;

    .line 7
    .line 8
    iput-object v1, v0, LZ2/P;->a:LX2/s;

    .line 9
    .line 10
    iget-object v1, p0, LZ2/P;->b:Lm3/c;

    .line 11
    .line 12
    iput-object v1, v0, LZ2/P;->b:Lm3/c;

    .line 13
    .line 14
    iget-object p0, p0, LZ2/P;->c:Lm3/c;

    .line 15
    .line 16
    iput-object p0, v0, LZ2/P;->c:Lm3/c;

    .line 17
    .line 18
    return-object v0
.end method

.method public final c(LX2/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/P;->a:LX2/s;

    .line 2
    .line 3
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "EmittableLinearProgressIndicator(modifier="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LZ2/P;->a:LX2/s;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", progress=0.0, indeterminate=false, color="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LZ2/P;->b:Lm3/c;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", backgroundColor="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LZ2/P;->c:Lm3/c;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 p0, 0x29

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method
