.class public final Lqk/g;
.super Lmk/a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lqk/f;

.field public final synthetic f:Lkotlin/jvm/internal/F;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lqk/f;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqk/g;->e:Lqk/f;

    .line 2
    .line 3
    iput-object p3, p0, Lqk/g;->f:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    invoke-direct {p0, p1, p2}, Lmk/a;-><init>(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object v0, p0, Lqk/g;->e:Lqk/f;

    .line 2
    .line 3
    iget-object v1, v0, Lqk/f;->a:Lqk/f$b;

    .line 4
    .line 5
    iget-object p0, p0, Lqk/g;->f:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lqk/v;

    .line 10
    .line 11
    invoke-virtual {v1, v0, p0}, Lqk/f$b;->a(Lqk/f;Lqk/v;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method
