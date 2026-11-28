.class public final synthetic LJ4/v3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$b;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LJ4/i4;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/v3;->a:LJ4/i4;

    .line 5
    .line 6
    iput p2, p0, LJ4/v3;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, LJ4/v3;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LJ4/n4;LJ4/q2$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/v3;->a:LJ4/i4;

    .line 2
    .line 3
    iget v1, p0, LJ4/v3;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1, v1}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget-wide v0, p0, LJ4/v3;->c:J

    .line 10
    .line 11
    invoke-virtual {p1, p2, v0, v1}, LJ4/n4;->seekTo(IJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
