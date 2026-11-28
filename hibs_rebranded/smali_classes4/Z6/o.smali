.class public final synthetic LZ6/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LZ6/n$b;

.field public final synthetic b:Z

.field public final synthetic c:[B

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:[B

.field public final synthetic g:I

.field public final synthetic h:LZ6/d;


# direct methods
.method public synthetic constructor <init>(LZ6/n$b;Z[BII[BILZ6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ6/o;->a:LZ6/n$b;

    .line 5
    .line 6
    iput-boolean p2, p0, LZ6/o;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LZ6/o;->c:[B

    .line 9
    .line 10
    iput p4, p0, LZ6/o;->d:I

    .line 11
    .line 12
    iput p5, p0, LZ6/o;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LZ6/o;->f:[B

    .line 15
    .line 16
    iput p7, p0, LZ6/o;->g:I

    .line 17
    .line 18
    iput-object p8, p0, LZ6/o;->h:LZ6/d;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, LZ6/o;->a:LZ6/n$b;

    .line 2
    .line 3
    iget-boolean v1, p0, LZ6/o;->b:Z

    .line 4
    .line 5
    iget-object v2, p0, LZ6/o;->c:[B

    .line 6
    .line 7
    iget v3, p0, LZ6/o;->d:I

    .line 8
    .line 9
    iget v4, p0, LZ6/o;->e:I

    .line 10
    .line 11
    iget-object v5, p0, LZ6/o;->f:[B

    .line 12
    .line 13
    iget v6, p0, LZ6/o;->g:I

    .line 14
    .line 15
    iget-object v7, p0, LZ6/o;->h:LZ6/d;

    .line 16
    .line 17
    invoke-static/range {v0 .. v7}, LZ6/n$b;->a(LZ6/n$b;Z[BII[BILZ6/d;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
