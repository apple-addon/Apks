.class public final LN6/f$a;
.super LN6/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public m:I

.field public n:Z

.field public o:LN6/f$b;

.field public p:Z

.field public q:LM6/c;

.field public r:Z

.field public s:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, LN6/h$a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM6/c;

    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, LM6/c;-><init>(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LN6/f$a;->q:LM6/c;

    .line 15
    .line 16
    sget-object v0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {v0}, LN6/g$c;->a()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 23
    .line 24
    invoke-virtual {v1}, LN6/g$c;->a()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    or-int/2addr v0, v1

    .line 29
    iput v0, p0, LN6/f$a;->m:I

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, LN6/f$a;->n:Z

    .line 33
    .line 34
    sget-object v1, LN6/f$b;->CollectionTypeNone:LN6/f$b;

    .line 35
    .line 36
    iput-object v1, p0, LN6/f$a;->o:LN6/f$b;

    .line 37
    .line 38
    iput-boolean v0, p0, LN6/f$a;->p:Z

    .line 39
    .line 40
    new-instance v1, LM6/c;

    .line 41
    .line 42
    new-instance v2, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-direct {v1, v2}, LM6/c;-><init>(Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, LN6/f$a;->q:LM6/c;

    .line 51
    .line 52
    iput-boolean v0, p0, LN6/f$a;->r:Z

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final a()LN6/g;
    .locals 1

    .line 1
    new-instance v0, LN6/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b(LN6/g$c;)V
    .locals 1

    .line 1
    const-string v0, "mediaType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LN6/f$a;->m:I

    .line 7
    .line 8
    invoke-virtual {p1}, LN6/g$c;->a()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    or-int/2addr p1, v0

    .line 13
    iput p1, p0, LN6/f$a;->m:I

    .line 14
    .line 15
    return-void
.end method

.method public final c(LN6/g$c;)V
    .locals 1

    .line 1
    const-string v0, "mediaType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LN6/g$c;->a()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LN6/f$a;->m:I

    .line 11
    .line 12
    return-void
.end method
