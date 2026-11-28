.class public final synthetic LJ4/L3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:Lz3/f;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lz3/f;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/L3;->a:Lz3/f;

    .line 5
    .line 6
    iput-boolean p2, p0, LJ4/L3;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/L3;->a:Lz3/f;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/L3;->b:Z

    .line 6
    .line 7
    invoke-virtual {p1, v0, p0}, Lz3/s;->u(Lz3/f;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
