.class public final LZ2/M;
.super LX2/m;
.source "MusicApp"


# instance fields
.field public d:LX2/s;


# virtual methods
.method public final a()LX2/s;
    .locals 0

    .line 1
    iget-object p0, p0, LZ2/M;->d:LX2/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LX2/k;
    .locals 2

    .line 1
    new-instance v0, LZ2/M;

    .line 2
    .line 3
    invoke-direct {v0}, LX2/q;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 7
    .line 8
    iput-object v1, v0, LZ2/M;->d:LX2/s;

    .line 9
    .line 10
    iget-object v1, p0, LZ2/M;->d:LX2/s;

    .line 11
    .line 12
    iput-object v1, v0, LZ2/M;->d:LX2/s;

    .line 13
    .line 14
    iget-object v1, p0, LX2/q;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, v0, LX2/q;->a:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v1, p0, LX2/q;->b:Ll3/f;

    .line 19
    .line 20
    iput-object v1, v0, LX2/q;->b:Ll3/f;

    .line 21
    .line 22
    iget p0, p0, LX2/q;->c:I

    .line 23
    .line 24
    iput p0, v0, LX2/q;->c:I

    .line 25
    .line 26
    return-object v0
.end method

.method public final c(LX2/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/M;->d:LX2/s;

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
    const-string v1, "EmittableCheckBox(modifier="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LZ2/M;->d:LX2/s;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", checked=false, text="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LX2/q;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", style="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LX2/q;->b:Ll3/f;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", colors=null, maxLines="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget p0, p0, LX2/q;->c:I

    .line 39
    .line 40
    const/16 v1, 0x29

    .line 41
    .line 42
    invoke-static {v0, p0, v1}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method
