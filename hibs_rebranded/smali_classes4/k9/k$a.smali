.class public Lk9/k$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk9/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final m:I = 0x0

.field public static final n:I = 0x1

.field public static final o:I = 0x2


# instance fields
.field public a:Ljava/util/Vector;

.field public b:Ljava/util/Vector;

.field public c:Z

.field public d:Z

.field public e:J

.field public f:J

.field public g:J

.field public h:I

.field public i:J

.field public j:Z

.field public k:I

.field public l:Ll9/i;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/Vector;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lk9/k$a;->a:Ljava/util/Vector;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lk9/k$a;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lk9/k$a;->d:Z

    .line 15
    .line 16
    const-wide/32 v1, 0xafc8

    .line 17
    .line 18
    .line 19
    iput-wide v1, p0, Lk9/k$a;->e:J

    .line 20
    .line 21
    const-wide/32 v1, 0x1b7740

    .line 22
    .line 23
    .line 24
    iput-wide v1, p0, Lk9/k$a;->f:J

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    iput v1, p0, Lk9/k$a;->h:I

    .line 28
    .line 29
    const-wide/32 v1, 0xea60

    .line 30
    .line 31
    .line 32
    iput-wide v1, p0, Lk9/k$a;->i:J

    .line 33
    .line 34
    iput-boolean v0, p0, Lk9/k$a;->j:Z

    .line 35
    .line 36
    iput v0, p0, Lk9/k$a;->k:I

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic a(Lk9/k$a;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lk9/k$a;->g:J

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b(Lk9/k$a;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lk9/k$a;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic c(Lk9/k$a;)Ljava/util/Vector;
    .locals 0

    .line 1
    iget-object p0, p0, Lk9/k$a;->a:Ljava/util/Vector;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lk9/k$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lk9/k$a;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(Lk9/k$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lk9/k$a;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(Lk9/k$a;)Ljava/util/Vector;
    .locals 0

    .line 1
    iget-object p0, p0, Lk9/k$a;->b:Ljava/util/Vector;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lk9/k$a;Ljava/util/Vector;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/k$a;->b:Ljava/util/Vector;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic h(Lk9/k$a;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lk9/k$a;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic i(Lk9/k$a;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lk9/k$a;->g:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic j(Lk9/k$a;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lk9/k$a;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic k(Lk9/k$a;Ll9/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/k$a;->l:Ll9/i;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic l(Lk9/k$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lk9/k$a;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic m(Lk9/k$a;I)V
    .locals 0

    .line 1
    iput p1, p0, Lk9/k$a;->h:I

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic n(Lk9/k$a;I)V
    .locals 0

    .line 1
    iput p1, p0, Lk9/k$a;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic o(Lk9/k$a;)Ll9/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lk9/k$a;->l:Ll9/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic p(Lk9/k$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lk9/k$a;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic q(Lk9/k$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lk9/k$a;->h:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic r(Lk9/k$a;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lk9/k$a;->e:J

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic s(Lk9/k$a;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lk9/k$a;->e:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic t(Lk9/k$a;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lk9/k$a;->f:J

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic u(Lk9/k$a;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lk9/k$a;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic v(Lk9/k$a;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lk9/k$a;->c:Z

    .line 2
    .line 3
    return-void
.end method
