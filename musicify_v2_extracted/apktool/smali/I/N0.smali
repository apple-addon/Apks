.class public final LI/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LI/C0;

.field public final synthetic b:LI/C0$d;


# direct methods
.method public constructor <init>(LI/C0;LI/C0$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/N0;->a:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, LI/N0;->b:LI/C0$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LI/N0;->a:LI/C0;

    .line 2
    .line 3
    iget-object v0, v0, LI/C0;->i:LM0/q;

    .line 4
    .line 5
    iget-object p0, p0, LI/N0;->b:LI/C0$d;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
