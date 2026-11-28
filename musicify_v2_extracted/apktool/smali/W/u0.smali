.class public final LW/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LW/v0;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LW/v0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/u0;->a:LW/v0;

    .line 5
    .line 6
    iput-object p2, p0, LW/u0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LW/u0;->a:LW/v0;

    .line 2
    .line 3
    iget-object v0, v0, LW/v0;->c:LF/L;

    .line 4
    .line 5
    iget-object p0, p0, LW/u0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, LF/L;->k(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
