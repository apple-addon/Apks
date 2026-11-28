.class public final LJ4/q4$a;
.super LZf/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/q4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LZf/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final h:I

.field public final j:LJ4/v4;


# direct methods
.method public constructor <init>(ILJ4/v4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZf/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ4/q4$a;->h:I

    .line 5
    .line 6
    iput-object p2, p0, LJ4/q4$a;->j:LJ4/v4;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final q()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/q4$a;->j:LJ4/v4;

    .line 2
    .line 3
    invoke-super {p0, v0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
