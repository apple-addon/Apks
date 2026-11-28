.class public final Ljk/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljk/D$a;
    }
.end annotation


# instance fields
.field public H:Ljk/d;

.field public final a:Ljk/A;

.field public final b:Ljk/z;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:Ljk/s;

.field public final f:Ljk/t;

.field public final g:Ljk/F;

.field public final h:Ljk/D;

.field public final j:Ljk/D;

.field public final k:Ljk/D;

.field public final l:J

.field public final x:J

.field public final y:Lnk/c;


# direct methods
.method public constructor <init>(Ljk/A;Ljk/z;Ljava/lang/String;ILjk/s;Ljk/t;Ljk/F;Ljk/D;Ljk/D;Ljk/D;JJLnk/c;)V
    .locals 1

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protocol"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "message"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ljk/D;->a:Ljk/A;

    .line 20
    .line 21
    iput-object p2, p0, Ljk/D;->b:Ljk/z;

    .line 22
    .line 23
    iput-object p3, p0, Ljk/D;->c:Ljava/lang/String;

    .line 24
    .line 25
    iput p4, p0, Ljk/D;->d:I

    .line 26
    .line 27
    iput-object p5, p0, Ljk/D;->e:Ljk/s;

    .line 28
    .line 29
    iput-object p6, p0, Ljk/D;->f:Ljk/t;

    .line 30
    .line 31
    iput-object p7, p0, Ljk/D;->g:Ljk/F;

    .line 32
    .line 33
    iput-object p8, p0, Ljk/D;->h:Ljk/D;

    .line 34
    .line 35
    iput-object p9, p0, Ljk/D;->j:Ljk/D;

    .line 36
    .line 37
    iput-object p10, p0, Ljk/D;->k:Ljk/D;

    .line 38
    .line 39
    iput-wide p11, p0, Ljk/D;->l:J

    .line 40
    .line 41
    iput-wide p13, p0, Ljk/D;->x:J

    .line 42
    .line 43
    move-object/from16 p1, p15

    .line 44
    .line 45
    iput-object p1, p0, Ljk/D;->y:Lnk/c;

    .line 46
    .line 47
    return-void
.end method

.method public static b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Ljk/D;->f:Ljk/t;

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    :cond_0
    return-object p0
.end method


# virtual methods
.method public final a()Ljk/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ljk/D;->H:Ljk/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljk/d;->n:Ljk/d;

    .line 6
    .line 7
    iget-object v0, p0, Ljk/D;->f:Ljk/t;

    .line 8
    .line 9
    invoke-static {v0}, Ljk/d$b;->a(Ljk/t;)Ljk/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Ljk/D;->H:Ljk/d;

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public final c()Z
    .locals 2

    .line 1
    const/16 v0, 0xc8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget p0, p0, Ljk/D;->d:I

    .line 5
    .line 6
    if-gt v0, p0, :cond_0

    .line 7
    .line 8
    const/16 v0, 0x12c

    .line 9
    .line 10
    if-ge p0, v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    return v1
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object p0, p0, Ljk/D;->g:Ljk/F;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljk/F;->close()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v0, "response is not eligible for a body and must not be closed"

    .line 12
    .line 13
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method

.method public final h()Ljk/D$a;
    .locals 3

    .line 1
    new-instance v0, Ljk/D$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ljk/D;->a:Ljk/A;

    .line 7
    .line 8
    iput-object v1, v0, Ljk/D$a;->a:Ljk/A;

    .line 9
    .line 10
    iget-object v1, p0, Ljk/D;->b:Ljk/z;

    .line 11
    .line 12
    iput-object v1, v0, Ljk/D$a;->b:Ljk/z;

    .line 13
    .line 14
    iget v1, p0, Ljk/D;->d:I

    .line 15
    .line 16
    iput v1, v0, Ljk/D$a;->c:I

    .line 17
    .line 18
    iget-object v1, p0, Ljk/D;->c:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v1, v0, Ljk/D$a;->d:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p0, Ljk/D;->e:Ljk/s;

    .line 23
    .line 24
    iput-object v1, v0, Ljk/D$a;->e:Ljk/s;

    .line 25
    .line 26
    iget-object v1, p0, Ljk/D;->f:Ljk/t;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljk/t;->f()Ljk/t$a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, v0, Ljk/D$a;->f:Ljk/t$a;

    .line 33
    .line 34
    iget-object v1, p0, Ljk/D;->g:Ljk/F;

    .line 35
    .line 36
    iput-object v1, v0, Ljk/D$a;->g:Ljk/F;

    .line 37
    .line 38
    iget-object v1, p0, Ljk/D;->h:Ljk/D;

    .line 39
    .line 40
    iput-object v1, v0, Ljk/D$a;->h:Ljk/D;

    .line 41
    .line 42
    iget-object v1, p0, Ljk/D;->j:Ljk/D;

    .line 43
    .line 44
    iput-object v1, v0, Ljk/D$a;->i:Ljk/D;

    .line 45
    .line 46
    iget-object v1, p0, Ljk/D;->k:Ljk/D;

    .line 47
    .line 48
    iput-object v1, v0, Ljk/D$a;->j:Ljk/D;

    .line 49
    .line 50
    iget-wide v1, p0, Ljk/D;->l:J

    .line 51
    .line 52
    iput-wide v1, v0, Ljk/D$a;->k:J

    .line 53
    .line 54
    iget-wide v1, p0, Ljk/D;->x:J

    .line 55
    .line 56
    iput-wide v1, v0, Ljk/D$a;->l:J

    .line 57
    .line 58
    iget-object p0, p0, Ljk/D;->y:Lnk/c;

    .line 59
    .line 60
    iput-object p0, v0, Ljk/D$a;->m:Lnk/c;

    .line 61
    .line 62
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Response{protocol="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ljk/D;->b:Ljk/z;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", code="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Ljk/D;->d:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", message="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Ljk/D;->c:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", url="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Ljk/D;->a:Ljk/A;

    .line 39
    .line 40
    iget-object p0, p0, Ljk/A;->a:Ljk/u;

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const/16 p0, 0x7d

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method
