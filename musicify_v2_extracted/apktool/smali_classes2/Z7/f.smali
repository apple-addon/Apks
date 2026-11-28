.class public final LZ7/f;
.super Landroidx/paging/h$b;
.source "MusicApp"


# instance fields
.field public final a:LZ6/f;

.field public final b:I


# direct methods
.method public constructor <init>(LZ6/f;ZI)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const p3, 0x7fffffff

    .line 5
    .line 6
    .line 7
    :goto_0
    invoke-direct {p0}, Landroidx/paging/h$b;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LZ7/f;->a:LZ6/f;

    .line 11
    .line 12
    iput p3, p0, LZ7/f;->b:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/h;
    .locals 2

    .line 1
    new-instance v0, LZ7/e;

    .line 2
    .line 3
    iget-object v1, p0, LZ7/f;->a:LZ6/f;

    .line 4
    .line 5
    iget p0, p0, LZ7/f;->b:I

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, LZ7/d;-><init>(LZ6/f;I)V

    .line 8
    .line 9
    .line 10
    iput-object v1, v0, LZ7/e;->g:LZ6/f;

    .line 11
    .line 12
    return-object v0
.end method
