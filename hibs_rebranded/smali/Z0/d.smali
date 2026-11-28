.class public final LZ0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ0/d$c;,
        LZ0/d$a;,
        LZ0/d$b;
    }
.end annotation


# static fields
.field public static final h:LZ0/d$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final i:Ljava/lang/String; = "SupportSQLite"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public final a:Landroid/content/Context;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final c:LY0/f$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Z

.field public final e:Z

.field public final f:Lac/D;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lac/D<",
            "LZ0/d$c;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LZ0/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LZ0/d$a;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LZ0/d;->h:LZ0/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;)V
    .locals 9
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # LY0/f$a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lxc/i;
    .end annotation

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v7, 0x18

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v8}, LZ0/d;-><init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;ZZILzc/w;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;Z)V
    .locals 9
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # LY0/f$a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lxc/i;
    .end annotation

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-direct/range {v1 .. v8}, LZ0/d;-><init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;ZZILzc/w;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;ZZ)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # LY0/f$a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lxc/i;
    .end annotation

    .line 3
    const-string v0, "context"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LZ0/d;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, LZ0/d;->b:Ljava/lang/String;

    .line 7
    iput-object p3, p0, LZ0/d;->c:LY0/f$a;

    .line 8
    iput-boolean p4, p0, LZ0/d;->d:Z

    .line 9
    iput-boolean p5, p0, LZ0/d;->e:Z

    .line 10
    new-instance p1, LZ0/d$d;

    invoke-direct {p1, p0}, LZ0/d$d;-><init>(LZ0/d;)V

    invoke-static {p1}, Lac/E;->c(Lyc/a;)Lac/D;

    move-result-object p1

    iput-object p1, p0, LZ0/d;->f:Lac/D;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;ZZILzc/w;)V
    .locals 7

    .line 11
    and-int/lit8 p7, p6, 0x8

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    const/4 v5, 0x0

    goto :goto_0

    :cond_0
    move v5, p4

    :goto_0
    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    const/4 v6, 0x0

    goto :goto_1

    :cond_1
    move v6, p5

    :goto_1
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    .line 12
    invoke-direct/range {v1 .. v6}, LZ0/d;-><init>(Landroid/content/Context;Ljava/lang/String;LY0/f$a;ZZ)V

    return-void
.end method

.method public static final synthetic c(LZ0/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LZ0/d;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic e(LZ0/d;)LY0/f$a;
    .locals 0

    .line 1
    iget-object p0, p0, LZ0/d;->c:LY0/f$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LZ0/d;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LZ0/d;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LZ0/d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LZ0/d;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LZ0/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LZ0/d;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic j(LZ0/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LZ0/d;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static m(LZ0/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LZ0/d;->f:Lac/D;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ0/d;->f:Lac/D;

    .line 2
    .line 3
    invoke-interface {v0}, Lac/D;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LZ0/d;->k()LZ0/d$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LZ0/d$c;->close()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public g2()LY0/e;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, LZ0/d;->k()LZ0/d$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, LZ0/d$c;->k(Z)LY0/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LZ0/d;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()LZ0/d$c;
    .locals 1

    .line 1
    iget-object v0, p0, LZ0/d;->f:Lac/D;

    .line 2
    .line 3
    invoke-interface {v0}, Lac/D;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LZ0/d$c;

    .line 8
    .line 9
    return-object v0
.end method

.method public l2()LY0/e;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, LZ0/d;->k()LZ0/d$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, LZ0/d$c;->k(Z)LY0/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LZ0/d;->f:Lac/D;

    .line 2
    .line 3
    invoke-interface {v0}, Lac/D;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LZ0/d;->k()LZ0/d$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, LY0/c$a;->h(Landroid/database/sqlite/SQLiteOpenHelper;Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput-boolean p1, p0, LZ0/d;->g:Z

    .line 17
    .line 18
    return-void
.end method
