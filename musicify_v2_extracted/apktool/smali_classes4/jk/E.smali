.class public final Ljk/E;
.super Ljk/F;
.source "MusicApp"


# instance fields
.field public final synthetic a:Ljk/w;

.field public final synthetic b:J

.field public final synthetic c:Lwk/f;


# direct methods
.method public constructor <init>(Ljk/w;JLwk/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljk/E;->a:Ljk/w;

    .line 2
    .line 3
    iput-wide p2, p0, Ljk/E;->b:J

    .line 4
    .line 5
    iput-object p4, p0, Ljk/E;->c:Lwk/f;

    .line 6
    .line 7
    invoke-direct {p0}, Ljk/F;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Ljk/E;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final c()Ljk/w;
    .locals 0

    .line 1
    iget-object p0, p0, Ljk/E;->a:Ljk/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Lwk/h;
    .locals 0

    .line 1
    iget-object p0, p0, Ljk/E;->c:Lwk/f;

    .line 2
    .line 3
    return-object p0
.end method
