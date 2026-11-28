.class public final synthetic Lpg/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPg/b;


# instance fields
.field public final synthetic a:Lpg/i;

.field public final synthetic b:Lpg/a;


# direct methods
.method public synthetic constructor <init>(Lpg/i;Lpg/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpg/f;->a:Lpg/i;

    .line 5
    .line 6
    iput-object p2, p0, Lpg/f;->b:Lpg/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lpg/f;->a:Lpg/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lpg/f;->b:Lpg/a;

    .line 7
    .line 8
    iget-object v1, p0, Lpg/a;->f:Lpg/d;

    .line 9
    .line 10
    new-instance v2, Lpg/v;

    .line 11
    .line 12
    invoke-direct {v2, p0, v0}, Lpg/v;-><init>(Lpg/a;Lpg/b;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v1, v2}, Lpg/d;->c(Lpg/v;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
