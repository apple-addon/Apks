.class public Lz9/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation runtime Lorg/junit/Test;
    .end annotation

    .line 1
    const-string v5, "-t"

    .line 2
    .line 3
    const-string v6, "utf-8"

    .line 4
    .line 5
    const-string v0, "-m"

    .line 6
    .line 7
    const-string v1, "-r"

    .line 8
    .line 9
    const-string v2, "testdocuments/invalidcharsetdocument/"

    .line 10
    .line 11
    const-string v3, "-o"

    .line 12
    .line 13
    const-string v4, "testoutput/"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "valid"

    .line 20
    .line 21
    invoke-static {v1}, LF9/b;->b(Ljava/lang/String;)LF9/b$a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v0}, Lz9/c;->g([Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/io/PrintStream;->flush()V

    .line 31
    .line 32
    .line 33
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/PrintStream;->flush()V

    .line 36
    .line 37
    .line 38
    const-wide/16 v3, 0x1388

    .line 39
    .line 40
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LF9/b$a;->a()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v3, "Did not find \""

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, "\" in system out."

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v1, v0}, Ljunit/framework/Assert;->assertTrue(Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public b()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation runtime Lorg/junit/Test;
    .end annotation

    .line 1
    const-string v5, "-t"

    .line 2
    .line 3
    const-string v6, "utf-8"

    .line 4
    .line 5
    const-string v0, "-m"

    .line 6
    .line 7
    const-string v1, "-r"

    .line 8
    .line 9
    const-string v2, "testdocuments/voiddocument/"

    .line 10
    .line 11
    const-string v3, "-o"

    .line 12
    .line 13
    const-string v4, "testoutput/"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Skipping transformation of document /home/achim/workspace/cpdetector/testdocuments/voiddocument/Voiderror.htm because it\'s charset could not be detected."

    .line 20
    .line 21
    invoke-static {v1}, LF9/b;->b(Ljava/lang/String;)LF9/b$a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v0}, Lz9/c;->g([Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/io/PrintStream;->flush()V

    .line 31
    .line 32
    .line 33
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/PrintStream;->flush()V

    .line 36
    .line 37
    .line 38
    const-wide/16 v3, 0x1388

    .line 39
    .line 40
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LF9/b$a;->a()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v3, "Did not find \""

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, "\" in system out."

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v1, v0}, Ljunit/framework/Assert;->assertTrue(Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
