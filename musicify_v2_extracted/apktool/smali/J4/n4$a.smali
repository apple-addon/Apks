.class public final LJ4/n4$a;
.super Lz3/M;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/n4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final j:Ljava/lang/Object;


# instance fields
.field public final e:Lz3/w;

.field public final f:Z

.field public final g:Z

.field public final h:Lz3/w$f;

.field public final i:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ4/n4$a;->j:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LJ4/n4;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lz3/M;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LJ4/n4;->c()Lz3/w;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LJ4/n4$a;->e:Lz3/w;

    .line 9
    .line 10
    invoke-virtual {p1}, LJ4/n4;->k()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, LJ4/n4$a;->f:Z

    .line 15
    .line 16
    invoke-virtual {p1}, LJ4/n4;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput-boolean v0, p0, LJ4/n4$a;->g:Z

    .line 21
    .line 22
    invoke-virtual {p1}, LJ4/n4;->l0()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    sget-object v0, Lz3/w$f;->f:Lz3/w$f;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    iput-object v0, p0, LJ4/n4$a;->h:Lz3/w$f;

    .line 33
    .line 34
    invoke-virtual {p1}, LJ4/n4;->getContentDuration()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    invoke-static {v0, v1}, LC3/d0;->N(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    iput-wide v0, p0, LJ4/n4$a;->i:J

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    sget-object p0, LJ4/n4$a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, -0x1

    .line 12
    return p0
.end method

.method public final f(ILz3/M$b;Z)Lz3/M$b;
    .locals 10

    .line 1
    sget-object v1, LJ4/n4$a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v8, Lz3/a;->f:Lz3/a;

    .line 7
    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    iget-wide v4, p0, LJ4/n4$a;->i:J

    .line 11
    .line 12
    const-wide/16 v6, 0x0

    .line 13
    .line 14
    move-object v2, v1

    .line 15
    move-object v0, p2

    .line 16
    invoke-virtual/range {v0 .. v9}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    iput-boolean p0, v0, Lz3/M$b;->f:Z

    .line 21
    .line 22
    return-object v0
.end method

.method public final h()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final l(I)Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, LJ4/n4$a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m(ILz3/M$d;J)Lz3/M$d;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, LJ4/n4$a;->j:Ljava/lang/Object;

    .line 4
    .line 5
    iget-wide v2, v0, LJ4/n4$a;->i:J

    .line 6
    .line 7
    const/16 v17, 0x0

    .line 8
    .line 9
    move-wide v15, v2

    .line 10
    iget-object v2, v0, LJ4/n4$a;->e:Lz3/w;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    iget-boolean v10, v0, LJ4/n4$a;->f:Z

    .line 29
    .line 30
    iget-boolean v11, v0, LJ4/n4$a;->g:Z

    .line 31
    .line 32
    iget-object v12, v0, LJ4/n4$a;->h:Lz3/w$f;

    .line 33
    .line 34
    const-wide/16 v13, 0x0

    .line 35
    .line 36
    const/16 v18, 0x0

    .line 37
    .line 38
    const-wide/16 v19, 0x0

    .line 39
    .line 40
    move-object/from16 v0, p2

    .line 41
    .line 42
    invoke-virtual/range {v0 .. v20}, Lz3/M$d;->b(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJ)V

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    iput-boolean v1, v0, Lz3/M$d;->l:Z

    .line 47
    .line 48
    return-object v0
.end method

.method public final o()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
