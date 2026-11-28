.class public final synthetic LJ4/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;


# instance fields
.field public final synthetic a:Lz3/w;

.field public final synthetic b:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Lz3/w;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/O0;->a:Lz3/w;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/O0;->b:Ljava/lang/Integer;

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
    iget-object v0, p0, LJ4/O0;->b:Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object p0, p0, LJ4/O0;->a:Lz3/w;

    .line 10
    .line 11
    invoke-interface {p1, p0, v0}, Lz3/F$c;->onMediaItemTransition(Lz3/w;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
