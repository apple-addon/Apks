.class public abstract LN6/h$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field public a:LN6/l;

.field public b:LN6/j;

.field public c:LN6/g$a;

.field public d:LN6/g$b;

.field public e:LN6/d;

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:I

.field public j:Z

.field public k:Z

.field public l:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 5
    .line 6
    invoke-static {v0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LN6/h$a;->a:LN6/l;

    .line 11
    .line 12
    new-instance v0, LN6/j;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, LN6/j;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LN6/h$a;->b:LN6/j;

    .line 19
    .line 20
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 21
    .line 22
    iput-object v0, p0, LN6/h$a;->c:LN6/g$a;

    .line 23
    .line 24
    sget-object v0, LN6/g$b;->Unknown:LN6/g$b;

    .line 25
    .line 26
    iput-object v0, p0, LN6/h$a;->d:LN6/g$b;

    .line 27
    .line 28
    new-instance v0, LN6/d;

    .line 29
    .line 30
    invoke-direct {v0}, LN6/d;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LN6/h$a;->e:LN6/d;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, LN6/h$a;->f:Z

    .line 37
    .line 38
    iput-boolean v1, p0, LN6/h$a;->g:Z

    .line 39
    .line 40
    iput-boolean v1, p0, LN6/h$a;->h:Z

    .line 41
    .line 42
    iput v1, p0, LN6/h$a;->i:I

    .line 43
    .line 44
    iput-boolean v1, p0, LN6/h$a;->j:Z

    .line 45
    .line 46
    iput-boolean v1, p0, LN6/h$a;->l:Z

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public abstract a()LN6/g;
.end method
