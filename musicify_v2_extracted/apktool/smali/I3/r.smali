.class public final synthetic LI3/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;


# instance fields
.field public final synthetic a:LI3/s0;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LI3/s0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/r;->a:LI3/s0;

    .line 5
    .line 6
    iput p2, p0, LI3/r;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LI3/r;->a:LI3/s0;

    .line 4
    .line 5
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 6
    .line 7
    iget p0, p0, LI3/r;->b:I

    .line 8
    .line 9
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
