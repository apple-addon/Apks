.class public final LO4/L$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO4/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Z

.field public b:Z

.field public c:I

.field public d:Z

.field public e:Z

.field public f:I

.field public g:I

.field public h:I

.field public i:I


# virtual methods
.method public final a()LO4/L;
    .locals 10

    .line 1
    new-instance v0, LO4/L;

    .line 2
    .line 3
    iget-boolean v1, p0, LO4/L$a;->a:Z

    .line 4
    .line 5
    iget-boolean v2, p0, LO4/L$a;->b:Z

    .line 6
    .line 7
    iget v3, p0, LO4/L$a;->c:I

    .line 8
    .line 9
    iget-boolean v4, p0, LO4/L$a;->d:Z

    .line 10
    .line 11
    iget-boolean v5, p0, LO4/L$a;->e:Z

    .line 12
    .line 13
    iget v6, p0, LO4/L$a;->f:I

    .line 14
    .line 15
    iget v7, p0, LO4/L$a;->g:I

    .line 16
    .line 17
    iget v8, p0, LO4/L$a;->h:I

    .line 18
    .line 19
    iget v9, p0, LO4/L$a;->i:I

    .line 20
    .line 21
    invoke-direct/range {v0 .. v9}, LO4/L;-><init>(ZZIZZIIII)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
