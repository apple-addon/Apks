.class public final LLe/v;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:LLe/w;


# direct methods
.method public constructor <init>(LLe/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLe/v;->a:LLe/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LLe/h;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/DeadObjectException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LLe/v;->a:LLe/w;

    .line 2
    .line 3
    invoke-virtual {p0}, Lne/b;->z()Landroid/os/IInterface;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LLe/h;

    .line 8
    .line 9
    return-object p0
.end method
