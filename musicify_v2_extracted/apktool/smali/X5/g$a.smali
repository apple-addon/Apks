.class public final LX5/g$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX5/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Li6/c;

.field public c:Lai/t;

.field public d:LX5/b;

.field public final e:Ln6/j;

.field public f:LD1/v;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LX5/g$a;->a:Landroid/content/Context;

    .line 9
    .line 10
    sget-object p1, Ln6/f;->a:Li6/c;

    .line 11
    .line 12
    iput-object p1, p0, LX5/g$a;->b:Li6/c;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, LX5/g$a;->c:Lai/t;

    .line 16
    .line 17
    iput-object p1, p0, LX5/g$a;->d:LX5/b;

    .line 18
    .line 19
    new-instance v0, Ln6/j;

    .line 20
    .line 21
    invoke-direct {v0}, Ln6/j;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LX5/g$a;->e:Ln6/j;

    .line 25
    .line 26
    iput-object p1, p0, LX5/g$a;->f:LD1/v;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()LX5/n;
    .locals 9

    .line 1
    new-instance v0, LX5/n;

    .line 2
    .line 3
    new-instance v1, LX5/d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LX5/d;-><init>(LX5/g$a;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    new-instance v1, LX5/e;

    .line 13
    .line 14
    invoke-direct {v1, p0}, LX5/e;-><init>(LX5/g$a;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v1, p0, LX5/g$a;->c:Lai/t;

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    sget-object v1, LX5/f;->a:LX5/f;

    .line 26
    .line 27
    invoke-static {v1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :cond_0
    move-object v5, v1

    .line 32
    iget-object v1, p0, LX5/g$a;->d:LX5/b;

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    new-instance v1, LX5/b;

    .line 37
    .line 38
    invoke-direct {v1}, LX5/b;-><init>()V

    .line 39
    .line 40
    .line 41
    :cond_1
    move-object v6, v1

    .line 42
    iget-object v7, p0, LX5/g$a;->e:Ln6/j;

    .line 43
    .line 44
    iget-object v8, p0, LX5/g$a;->f:LD1/v;

    .line 45
    .line 46
    iget-object v1, p0, LX5/g$a;->a:Landroid/content/Context;

    .line 47
    .line 48
    iget-object v2, p0, LX5/g$a;->b:Li6/c;

    .line 49
    .line 50
    invoke-direct/range {v0 .. v8}, LX5/n;-><init>(Landroid/content/Context;Li6/c;Lai/t;Lai/t;Lai/t;LX5/b;Ln6/j;LD1/v;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
