.class public Lcom/fasterxml/jackson/core/f;
.super Lcom/fasterxml/jackson/core/y;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/C;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/fasterxml/jackson/core/f$a;
    }
.end annotation


# static fields
.field public static final m:Ljava/lang/String; = "JSON"

.field public static final n:I

.field public static final o:I

.field public static final p:I

.field public static final q:Lcom/fasterxml/jackson/core/u;

.field public static final r:C = '\"'

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final transient a:LD3/b;

.field public final transient b:LD3/a;

.field public c:I

.field public d:I

.field public e:I

.field public f:Lcom/fasterxml/jackson/core/s;

.field public g:LA3/b;

.field public h:LA3/e;

.field public i:LA3/k;

.field public j:Lcom/fasterxml/jackson/core/u;

.field public k:I

.field public final l:C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/fasterxml/jackson/core/f$a;->a()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, Lcom/fasterxml/jackson/core/f;->n:I

    .line 6
    .line 7
    invoke-static {}, Lcom/fasterxml/jackson/core/l$a;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sput v0, Lcom/fasterxml/jackson/core/f;->o:I

    .line 12
    .line 13
    invoke-static {}, Lcom/fasterxml/jackson/core/i$b;->a()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, Lcom/fasterxml/jackson/core/f;->p:I

    .line 18
    .line 19
    sget-object v0, LF3/e;->h:LA3/m;

    .line 20
    .line 21
    sput-object v0, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/fasterxml/jackson/core/f;-><init>(Lcom/fasterxml/jackson/core/s;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;Lcom/fasterxml/jackson/core/s;)V
    .locals 1

    .line 11
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/y;-><init>()V

    .line 12
    invoke-static {}, LD3/b;->o()LD3/b;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 13
    invoke-static {}, LD3/a;->F()LD3/a;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 14
    sget v0, Lcom/fasterxml/jackson/core/f;->n:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 15
    sget v0, Lcom/fasterxml/jackson/core/f;->o:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 16
    sget v0, Lcom/fasterxml/jackson/core/f;->p:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 17
    sget-object v0, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 18
    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 19
    iget p2, p1, Lcom/fasterxml/jackson/core/f;->c:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 20
    iget p2, p1, Lcom/fasterxml/jackson/core/f;->d:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 21
    iget p2, p1, Lcom/fasterxml/jackson/core/f;->e:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 22
    iget-object p2, p1, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 23
    iget-object p2, p1, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 24
    iget-object p2, p1, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 25
    iget-object p2, p1, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 26
    iget p2, p1, Lcom/fasterxml/jackson/core/f;->k:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->k:I

    .line 27
    iget-char p1, p1, Lcom/fasterxml/jackson/core/f;->l:C

    iput-char p1, p0, Lcom/fasterxml/jackson/core/f;->l:C

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/g;)V
    .locals 1

    .line 28
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/y;-><init>()V

    .line 29
    invoke-static {}, LD3/b;->o()LD3/b;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 30
    invoke-static {}, LD3/a;->F()LD3/a;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 31
    sget v0, Lcom/fasterxml/jackson/core/f;->n:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 32
    sget v0, Lcom/fasterxml/jackson/core/f;->o:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 33
    sget v0, Lcom/fasterxml/jackson/core/f;->p:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 34
    sget-object v0, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 36
    iget v0, p1, Lcom/fasterxml/jackson/core/x;->a:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 37
    iget v0, p1, Lcom/fasterxml/jackson/core/x;->b:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 38
    iget v0, p1, Lcom/fasterxml/jackson/core/x;->c:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 39
    iget-object v0, p1, Lcom/fasterxml/jackson/core/x;->d:LA3/e;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 40
    iget-object v0, p1, Lcom/fasterxml/jackson/core/x;->e:LA3/k;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 41
    iget-object v0, p1, Lcom/fasterxml/jackson/core/g;->i:LA3/b;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 42
    iget-object v0, p1, Lcom/fasterxml/jackson/core/g;->j:Lcom/fasterxml/jackson/core/u;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 43
    iget v0, p1, Lcom/fasterxml/jackson/core/g;->k:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->k:I

    .line 44
    iget-char p1, p1, Lcom/fasterxml/jackson/core/g;->l:C

    iput-char p1, p0, Lcom/fasterxml/jackson/core/f;->l:C

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/s;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/y;-><init>()V

    .line 3
    invoke-static {}, LD3/b;->o()LD3/b;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 4
    invoke-static {}, LD3/a;->F()LD3/a;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 5
    sget v0, Lcom/fasterxml/jackson/core/f;->n:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 6
    sget v0, Lcom/fasterxml/jackson/core/f;->o:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 7
    sget v0, Lcom/fasterxml/jackson/core/f;->p:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 8
    sget-object v0, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 9
    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    const/16 p1, 0x22

    .line 10
    iput-char p1, p0, Lcom/fasterxml/jackson/core/f;->l:C

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/x;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/x<",
            "**>;Z)V"
        }
    .end annotation

    .line 45
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/y;-><init>()V

    .line 46
    invoke-static {}, LD3/b;->o()LD3/b;

    move-result-object p2

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 47
    invoke-static {}, LD3/a;->F()LD3/a;

    move-result-object p2

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 48
    sget p2, Lcom/fasterxml/jackson/core/f;->n:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 49
    sget p2, Lcom/fasterxml/jackson/core/f;->o:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 50
    sget p2, Lcom/fasterxml/jackson/core/f;->p:I

    iput p2, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 51
    sget-object p2, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    const/4 p2, 0x0

    .line 52
    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 53
    iget v0, p1, Lcom/fasterxml/jackson/core/x;->a:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 54
    iget v0, p1, Lcom/fasterxml/jackson/core/x;->b:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 55
    iget v0, p1, Lcom/fasterxml/jackson/core/x;->c:I

    iput v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 56
    iget-object v0, p1, Lcom/fasterxml/jackson/core/x;->d:LA3/e;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 57
    iget-object p1, p1, Lcom/fasterxml/jackson/core/x;->e:LA3/k;

    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 58
    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 59
    iput-object p2, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    const/4 p1, 0x0

    .line 60
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->k:I

    const/16 p1, 0x22

    .line 61
    iput-char p1, p0, Lcom/fasterxml/jackson/core/f;->l:C

    return-void
.end method

.method public static b0()Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fasterxml/jackson/core/x<",
            "**>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/fasterxml/jackson/core/g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public A()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/fasterxml/jackson/core/c;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public A0()Lcom/fasterxml/jackson/core/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public final C()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public C0()LA3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final D(Lcom/fasterxml/jackson/core/i$b;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public D0()LA3/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final E(Lcom/fasterxml/jackson/core/l$a;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public E0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/u;->getValue()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public F()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public F0(Lz3/c;)Lz3/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/fasterxml/jackson/core/f;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->G0(Lz3/c;)Lz3/d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public G(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "Failed copy(): "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, " (version: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->version()Lcom/fasterxml/jackson/core/B;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ") does not override copy(); it has to"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public G0(Lz3/c;)Lz3/d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, LB3/a;->h(Lz3/c;)Lz3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public H(Ljava/lang/Object;Z)LA3/d;
    .locals 2

    .line 1
    new-instance v0, LA3/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->X()LF3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2}, LA3/d;-><init>(LF3/a;Ljava/lang/Object;Z)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final H0(Lcom/fasterxml/jackson/core/f$a;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public I(Ljava/io/Writer;LA3/d;)Lcom/fasterxml/jackson/core/i;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v6, LB3/m;

    .line 2
    .line 3
    iget v2, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 4
    .line 5
    iget-object v3, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 6
    .line 7
    iget-char v5, p0, Lcom/fasterxml/jackson/core/f;->l:C

    .line 8
    .line 9
    move-object v0, v6

    .line 10
    move-object v1, p2

    .line 11
    move-object v4, p1

    .line 12
    invoke-direct/range {v0 .. v5}, LB3/m;-><init>(LA3/d;ILcom/fasterxml/jackson/core/s;Ljava/io/Writer;C)V

    .line 13
    .line 14
    .line 15
    iget p1, p0, Lcom/fasterxml/jackson/core/f;->k:I

    .line 16
    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v6, p1}, LB3/c;->J1(I)Lcom/fasterxml/jackson/core/i;

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v6, p1}, LB3/c;->A1(LA3/b;)Lcom/fasterxml/jackson/core/i;

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 30
    .line 31
    sget-object p2, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    .line 32
    .line 33
    if-eq p1, p2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v6, p1}, LB3/c;->R1(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/i;

    .line 36
    .line 37
    .line 38
    :cond_2
    return-object v6
.end method

.method public final I0(Lcom/fasterxml/jackson/core/v;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    and-int/2addr p1, v0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public final J0(Lcom/fasterxml/jackson/core/w;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    and-int/2addr p1, v0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public K(Ljava/lang/Object;)LA3/d;
    .locals 3

    .line 1
    new-instance v0, LA3/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->X()LF3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, p1, v2}, LA3/d;-><init>(LF3/a;Ljava/lang/Object;Z)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public K0()Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fasterxml/jackson/core/x<",
            "**>;"
        }
    .end annotation

    .line 1
    const-string v0, "Factory implementation for format (%s) MUST override `rebuild()` method"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->Z(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/fasterxml/jackson/core/g;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/fasterxml/jackson/core/g;-><init>(Lcom/fasterxml/jackson/core/f;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public L(Ljava/io/DataInput;LA3/d;)Lcom/fasterxml/jackson/core/l;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "InputData source not (yet?) supported for this format (%s)"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->Z(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LB3/a;->l(Ljava/io/DataInput;)I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 11
    .line 12
    iget v1, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LD3/a;->M(I)LD3/a;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    new-instance v0, LB3/j;

    .line 19
    .line 20
    iget v3, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 21
    .line 22
    iget-object v5, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p2

    .line 26
    move-object v4, p1

    .line 27
    invoke-direct/range {v1 .. v7}, LB3/j;-><init>(LA3/d;ILjava/io/DataInput;Lcom/fasterxml/jackson/core/s;LD3/a;I)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public L0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public M(Ljava/io/InputStream;LA3/d;)Lcom/fasterxml/jackson/core/l;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB3/a;

    .line 2
    .line 3
    invoke-direct {v0, p2, p1}, LB3/a;-><init>(LA3/d;Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 7
    .line 8
    iget-object v2, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 13
    .line 14
    iget v5, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 15
    .line 16
    invoke-virtual/range {v0 .. v5}, LB3/a;->c(ILcom/fasterxml/jackson/core/s;LD3/a;LD3/b;I)Lcom/fasterxml/jackson/core/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public M0(LA3/b;)Lcom/fasterxml/jackson/core/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public N(Ljava/io/Reader;LA3/d;)Lcom/fasterxml/jackson/core/l;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v6, LB3/i;

    .line 2
    .line 3
    iget v2, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 4
    .line 5
    iget-object v4, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 8
    .line 9
    iget v1, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LD3/b;->s(I)LD3/b;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    move-object v0, v6

    .line 16
    move-object v1, p2

    .line 17
    move-object v3, p1

    .line 18
    invoke-direct/range {v0 .. v5}, LB3/i;-><init>(LA3/d;ILjava/io/Reader;Lcom/fasterxml/jackson/core/s;LD3/b;)V

    .line 19
    .line 20
    .line 21
    return-object v6
.end method

.method public N0(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public O([BIILA3/d;)Lcom/fasterxml/jackson/core/l;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB3/a;

    .line 2
    .line 3
    invoke-direct {v0, p4, p1, p2, p3}, LB3/a;-><init>(LA3/d;[BII)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 7
    .line 8
    iget-object v2, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 13
    .line 14
    iget v5, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 15
    .line 16
    invoke-virtual/range {v0 .. v5}, LB3/a;->c(ILcom/fasterxml/jackson/core/s;LD3/a;LD3/b;I)Lcom/fasterxml/jackson/core/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public O0(LA3/e;)Lcom/fasterxml/jackson/core/f;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public P([CIILA3/d;Z)Lcom/fasterxml/jackson/core/l;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    new-instance v11, LB3/i;

    .line 3
    .line 4
    iget v3, v0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 5
    .line 6
    iget-object v5, v0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/fasterxml/jackson/core/f;->a:LD3/b;

    .line 9
    .line 10
    iget v2, v0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 11
    .line 12
    invoke-virtual {v1, v2}, LD3/b;->s(I)LD3/b;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    add-int v9, p2, p3

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v1, v11

    .line 20
    move-object/from16 v2, p4

    .line 21
    .line 22
    move-object v7, p1

    .line 23
    move v8, p2

    .line 24
    move/from16 v10, p5

    .line 25
    .line 26
    invoke-direct/range {v1 .. v10}, LB3/i;-><init>(LA3/d;ILjava/io/Reader;Lcom/fasterxml/jackson/core/s;LD3/b;[CIIZ)V

    .line 27
    .line 28
    .line 29
    return-object v11
.end method

.method public P0(LA3/k;)Lcom/fasterxml/jackson/core/f;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public Q(Ljava/io/OutputStream;LA3/d;)Lcom/fasterxml/jackson/core/i;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v6, LB3/k;

    .line 2
    .line 3
    iget v2, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 4
    .line 5
    iget-object v3, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 6
    .line 7
    iget-char v5, p0, Lcom/fasterxml/jackson/core/f;->l:C

    .line 8
    .line 9
    move-object v0, v6

    .line 10
    move-object v1, p2

    .line 11
    move-object v4, p1

    .line 12
    invoke-direct/range {v0 .. v5}, LB3/k;-><init>(LA3/d;ILcom/fasterxml/jackson/core/s;Ljava/io/OutputStream;C)V

    .line 13
    .line 14
    .line 15
    iget p1, p0, Lcom/fasterxml/jackson/core/f;->k:I

    .line 16
    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v6, p1}, LB3/c;->J1(I)Lcom/fasterxml/jackson/core/i;

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v6, p1}, LB3/c;->A1(LA3/b;)Lcom/fasterxml/jackson/core/i;

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 30
    .line 31
    sget-object p2, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    .line 32
    .line 33
    if-eq p1, p2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v6, p1}, LB3/c;->R1(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/i;

    .line 36
    .line 37
    .line 38
    :cond_2
    return-object v6
.end method

.method public Q0(Ljava/lang/String;)Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, LA3/m;

    .line 6
    .line 7
    invoke-direct {v0, p1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object p1, v0

    .line 11
    :goto_0
    iput-object p1, p0, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    .line 12
    .line 13
    return-object p0
.end method

.method public R(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;LA3/d;)Ljava/io/Writer;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    new-instance p2, LA3/o;

    .line 6
    .line 7
    invoke-direct {p2, p3, p1}, LA3/o;-><init>(LA3/d;Ljava/io/OutputStream;)V

    .line 8
    .line 9
    .line 10
    return-object p2

    .line 11
    :cond_0
    new-instance p3, Ljava/io/OutputStreamWriter;

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/e;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-direct {p3, p1, p2}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p3
.end method

.method public final S(Ljava/io/DataInput;LA3/d;)Ljava/io/DataInput;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1}, LA3/e;->a(LA3/d;Ljava/io/DataInput;)Ljava/io/DataInput;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    return-object p1
.end method

.method public final T(Ljava/io/InputStream;LA3/d;)Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1}, LA3/e;->b(LA3/d;Ljava/io/InputStream;)Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    return-object p1
.end method

.method public final U(Ljava/io/OutputStream;LA3/d;)Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1}, LA3/k;->a(LA3/d;Ljava/io/OutputStream;)Ljava/io/OutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    return-object p1
.end method

.method public final V(Ljava/io/Reader;LA3/d;)Ljava/io/Reader;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1}, LA3/e;->d(LA3/d;Ljava/io/Reader;)Ljava/io/Reader;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    return-object p1
.end method

.method public final W(Ljava/io/Writer;LA3/d;)Ljava/io/Writer;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->i:LA3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1}, LA3/k;->b(LA3/d;Ljava/io/Writer;)Ljava/io/Writer;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    return-object p1
.end method

.method public X()LF3/a;
    .locals 2

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/f$a;->e:Lcom/fasterxml/jackson/core/f$a;

    .line 2
    .line 3
    iget v1, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/fasterxml/jackson/core/f$a;->c(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LF3/b;->a()LF3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, LF3/a;

    .line 17
    .line 18
    invoke-direct {v0}, LF3/a;-><init>()V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final Y()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "JSON"

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public final Z(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->Y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object v1, v2, v3

    .line 19
    .line 20
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public c()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public c0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public d()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->Y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final d0(Lcom/fasterxml/jackson/core/f$a;Z)Lcom/fasterxml/jackson/core/f;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->w0(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->s0(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public e(Lcom/fasterxml/jackson/core/d;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/d;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    :cond_1
    return v0
.end method

.method public final e0(Lcom/fasterxml/jackson/core/i$b;Z)Lcom/fasterxml/jackson/core/f;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->x0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->u0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public f(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/y;->a(Ljava/io/DataOutput;)Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final f0(Lcom/fasterxml/jackson/core/l$a;Z)Lcom/fasterxml/jackson/core/f;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->y0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->v0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public g(Ljava/io/DataOutput;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/y;->a(Ljava/io/DataOutput;)Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public g0()Lcom/fasterxml/jackson/core/f;
    .locals 2

    .line 1
    const-class v0, Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->G(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/fasterxml/jackson/core/f;-><init>(Lcom/fasterxml/jackson/core/f;Lcom/fasterxml/jackson/core/s;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public h(Ljava/io/File;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileOutputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0, v0, p1}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p2}, LA3/d;->x(Lcom/fasterxml/jackson/core/e;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 15
    .line 16
    if-ne p2, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v0, p1}, Lcom/fasterxml/jackson/core/f;->U(Ljava/io/OutputStream;LA3/d;)Ljava/io/OutputStream;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p0, p2, p1}, Lcom/fasterxml/jackson/core/f;->Q(Ljava/io/OutputStream;LA3/d;)Lcom/fasterxml/jackson/core/i;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    invoke-virtual {p0, v0, p2, p1}, Lcom/fasterxml/jackson/core/f;->R(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;LA3/d;)Ljava/io/Writer;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p0, p2, p1}, Lcom/fasterxml/jackson/core/f;->W(Ljava/io/Writer;LA3/d;)Ljava/io/Writer;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p0, p2, p1}, Lcom/fasterxml/jackson/core/f;->I(Ljava/io/Writer;LA3/d;)Lcom/fasterxml/jackson/core/i;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public h0(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public i(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public i0(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p2}, LA3/d;->x(Lcom/fasterxml/jackson/core/e;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 10
    .line 11
    if-ne p2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->U(Ljava/io/OutputStream;LA3/d;)Ljava/io/OutputStream;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->Q(Ljava/io/OutputStream;LA3/d;)Lcom/fasterxml/jackson/core/i;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p0, p1, p2, v0}, Lcom/fasterxml/jackson/core/f;->R(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;LA3/d;)Ljava/io/Writer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->W(Ljava/io/Writer;LA3/d;)Ljava/io/Writer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->I(Ljava/io/Writer;LA3/d;)Lcom/fasterxml/jackson/core/i;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public j0(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->W(Ljava/io/Writer;LA3/d;)Ljava/io/Writer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->I(Ljava/io/Writer;LA3/d;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public k0(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l()Lcom/fasterxml/jackson/core/l;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "Non-blocking source not (yet?) supported for this format (%s)"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->Z(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->K(Ljava/lang/Object;)LA3/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->b:LD3/a;

    .line 12
    .line 13
    iget v2, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 14
    .line 15
    invoke-virtual {v1, v2}, LD3/a;->M(I)LD3/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, LC3/a;

    .line 20
    .line 21
    iget v3, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 22
    .line 23
    invoke-direct {v2, v0, v3, v1}, LC3/a;-><init>(LA3/d;ILD3/a;)V

    .line 24
    .line 25
    .line 26
    return-object v2
.end method

.method public l0(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/l;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->S(Ljava/io/DataInput;LA3/d;)Ljava/io/DataInput;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->L(Ljava/io/DataInput;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public m0(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Ljava/io/FileInputStream;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1, v0}, Lcom/fasterxml/jackson/core/f;->T(Ljava/io/InputStream;LA3/d;)Ljava/io/InputStream;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->M(Ljava/io/InputStream;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public n0(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->T(Ljava/io/InputStream;LA3/d;)Ljava/io/InputStream;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->M(Ljava/io/InputStream;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public o0(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->V(Ljava/io/Reader;LA3/d;)Ljava/io/Reader;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->N(Ljava/io/Reader;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v3

    .line 5
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const v0, 0x8000

    .line 10
    .line 11
    .line 12
    if-gt v3, v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/f;->c0()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4, v3}, LA3/d;->k(I)[C

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0, v3, v1, v0}, Ljava/lang/String;->getChars(II[CI)V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v5, 0x1

    .line 36
    move-object v0, p0

    .line 37
    invoke-virtual/range {v0 .. v5}, Lcom/fasterxml/jackson/core/f;->P([CIILA3/d;Z)Lcom/fasterxml/jackson/core/l;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_1
    :goto_0
    new-instance v0, Ljava/io/StringReader;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public q0([B)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/y;->b(Ljava/net/URL;)Ljava/io/InputStream;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->T(Ljava/io/InputStream;LA3/d;)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->M(Ljava/io/InputStream;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public r0([BII)Lcom/fasterxml/jackson/core/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/fasterxml/jackson/core/f;-><init>(Lcom/fasterxml/jackson/core/f;Lcom/fasterxml/jackson/core/s;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public s([B)Lcom/fasterxml/jackson/core/l;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    array-length v3, p1

    .line 12
    invoke-virtual {v1, v0, p1, v2, v3}, LA3/e;->c(LA3/d;[BII)Ljava/io/InputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Lcom/fasterxml/jackson/core/f;->M(Ljava/io/InputStream;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    array-length v1, p1

    .line 24
    invoke-virtual {p0, p1, v2, v1, v0}, Lcom/fasterxml/jackson/core/f;->O([BIILA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public s0(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 10
    .line 11
    return-object p0
.end method

.method public t([BII)Lcom/fasterxml/jackson/core/l;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1, v0, p1, p2, p3}, LA3/e;->c(LA3/d;[BII)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v1, v0}, Lcom/fasterxml/jackson/core/f;->M(Ljava/io/InputStream;LA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/fasterxml/jackson/core/f;->O([BIILA3/d;)Lcom/fasterxml/jackson/core/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public u([C)Lcom/fasterxml/jackson/core/l;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v1, v0}, Lcom/fasterxml/jackson/core/f;->v([CII)Lcom/fasterxml/jackson/core/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public u0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 10
    .line 11
    return-object p0
.end method

.method public v([CII)Lcom/fasterxml/jackson/core/l;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->h:LA3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/io/CharArrayReader;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2, p3}, Ljava/io/CharArrayReader;-><init>([CII)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/fasterxml/jackson/core/f;->H(Ljava/lang/Object;Z)LA3/d;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    move v3, p2

    .line 24
    move v4, p3

    .line 25
    invoke-virtual/range {v1 .. v6}, Lcom/fasterxml/jackson/core/f;->P([CIILA3/d;Z)Lcom/fasterxml/jackson/core/l;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public v0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 10
    .line 11
    return-object p0
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    sget-object v0, LB3/h;->a:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public w0(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->c:I

    .line 9
    .line 10
    return-object p0
.end method

.method public x()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/fasterxml/jackson/core/f;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const-string v0, "JSON"

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public x0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->e:I

    .line 9
    .line 10
    return-object p0
.end method

.method public y()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public y0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/fasterxml/jackson/core/f;->d:I

    .line 9
    .line 10
    return-object p0
.end method

.method public z()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/fasterxml/jackson/core/c;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public z0()LA3/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->g:LA3/b;

    .line 2
    .line 3
    return-object v0
.end method
