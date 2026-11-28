.class public final Ljk/B;
.super Ljk/C;
.source "MusicApp"


# instance fields
.field public final synthetic a:Ljk/w;

.field public final synthetic b:I

.field public final synthetic c:[B


# direct methods
.method public constructor <init>(ILjk/w;[B)V
    .locals 0

    .line 1
    iput-object p2, p0, Ljk/B;->a:Ljk/w;

    .line 2
    .line 3
    iput p1, p0, Ljk/B;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Ljk/B;->c:[B

    .line 6
    .line 7
    invoke-direct {p0}, Ljk/C;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget p0, p0, Ljk/B;->b:I

    .line 2
    .line 3
    int-to-long v0, p0

    .line 4
    return-wide v0
.end method

.method public final b()Ljk/w;
    .locals 0

    .line 1
    iget-object p0, p0, Ljk/B;->a:Ljk/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(Lwk/g;)V
    .locals 1

    .line 1
    iget v0, p0, Ljk/B;->b:I

    .line 2
    .line 3
    iget-object p0, p0, Ljk/B;->c:[B

    .line 4
    .line 5
    invoke-interface {p1, v0, p0}, Lwk/g;->t0(I[B)Lwk/g;

    .line 6
    .line 7
    .line 8
    return-void
.end method
