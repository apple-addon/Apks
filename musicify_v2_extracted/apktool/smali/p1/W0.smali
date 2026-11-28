.class public final Lp1/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/r0;


# instance fields
.field public final a:I

.field public final b:Ljava/util/ArrayList;

.field public c:Ljava/lang/Float;

.field public d:Ljava/lang/Float;

.field public e:Lw1/n;

.field public f:Lw1/n;


# direct methods
.method public constructor <init>(ILjava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lp1/W0;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lp1/W0;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lp1/W0;->c:Ljava/lang/Float;

    .line 10
    .line 11
    iput-object p1, p0, Lp1/W0;->d:Ljava/lang/Float;

    .line 12
    .line 13
    iput-object p1, p0, Lp1/W0;->e:Lw1/n;

    .line 14
    .line 15
    iput-object p1, p0, Lp1/W0;->f:Lw1/n;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final Z0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/W0;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
