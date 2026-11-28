.class public final LN6/b$a;
.super LN6/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public m:I

.field public n:Z

.field public o:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LN6/h$a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 5
    .line 6
    invoke-virtual {v0}, LN6/g$c;->a()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, LN6/b$a;->m:I

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, LN6/b$a;->n:Z

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()LN6/g;
    .locals 1

    .line 1
    new-instance v0, LN6/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN6/b;-><init>(LN6/b$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
