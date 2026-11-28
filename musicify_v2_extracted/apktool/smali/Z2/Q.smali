.class public final LZ2/Q;
.super LX2/m;
.source "MusicApp"


# instance fields
.field public d:LX2/s;

.field public e:Z


# virtual methods
.method public final a()LX2/s;
    .locals 0

    .line 1
    iget-object p0, p0, LZ2/Q;->d:LX2/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LX2/k;
    .locals 2

    .line 1
    new-instance v0, LZ2/Q;

    .line 2
    .line 3
    invoke-direct {v0}, LX2/q;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 7
    .line 8
    iput-object v1, v0, LZ2/Q;->d:LX2/s;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, LZ2/Q;->e:Z

    .line 12
    .line 13
    iget-object v1, p0, LZ2/Q;->d:LX2/s;

    .line 14
    .line 15
    iput-object v1, v0, LZ2/Q;->d:LX2/s;

    .line 16
    .line 17
    iget-boolean v1, p0, LZ2/Q;->e:Z

    .line 18
    .line 19
    iput-boolean v1, v0, LZ2/Q;->e:Z

    .line 20
    .line 21
    iget-object v1, p0, LX2/q;->a:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v1, v0, LX2/q;->a:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, p0, LX2/q;->b:Ll3/f;

    .line 26
    .line 27
    iput-object v1, v0, LX2/q;->b:Ll3/f;

    .line 28
    .line 29
    iget p0, p0, LX2/q;->c:I

    .line 30
    .line 31
    iput p0, v0, LX2/q;->c:I

    .line 32
    .line 33
    return-object v0
.end method

.method public final c(LX2/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/Q;->d:LX2/s;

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
    const-string v1, "EmittableRadioButton("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LX2/q;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", modifier="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LZ2/Q;->d:LX2/s;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", checked=false, enabled="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, LZ2/Q;->e:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", text="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, LX2/q;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", style="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, LX2/q;->b:Ll3/f;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", colors=null, maxLines="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget p0, p0, LX2/q;->c:I

    .line 59
    .line 60
    const-string v1, ", )"

    .line 61
    .line 62
    invoke-static {p0, v1, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
