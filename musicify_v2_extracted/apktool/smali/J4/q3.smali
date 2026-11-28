.class public final synthetic LJ4/q3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$c;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/i4;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/q3;->a:LJ4/i4;

    .line 5
    .line 6
    iput p2, p0, LJ4/q3;->b:I

    .line 7
    .line 8
    iput p3, p0, LJ4/q3;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(LJ4/n4;LJ4/q2$e;Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/q3;->a:LJ4/i4;

    .line 2
    .line 3
    iget v1, p0, LJ4/q3;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, p2, p1, v1}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget p0, p0, LJ4/q3;->c:I

    .line 10
    .line 11
    invoke-virtual {v0, p2, p1, p0}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-virtual {p1, v1, p0, p3}, LJ4/n4;->s(IILjava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
