.class public final Ld0/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "Le0/b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "Loi/l<",
            "Le0/b;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF/H;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ld0/a;->a:LF/H;

    .line 11
    .line 12
    new-instance v0, LF/H;

    .line 13
    .line 14
    invoke-direct {v0, v1}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Ld0/a;->b:LF/H;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, Le0/f;->b:Le0/f;

    .line 2
    .line 3
    iget-object p0, p0, Ld0/a;->a:LF/H;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LF/H;->g(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
