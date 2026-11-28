.class public final LCk/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LCk/l<",
        "LV/n;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LV/n;


# direct methods
.method public constructor <init>(LV/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/Z;->a:LV/n;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object p0, p0, LCk/Z;->a:LV/n;

    .line 2
    .line 3
    invoke-interface {p0}, LV/n;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-object p0, p0, LCk/Z;->a:LV/n;

    .line 2
    .line 3
    invoke-interface {p0}, LV/n;->d()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getData()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/Z;->a:LV/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/Z;->a:LV/n;

    .line 2
    .line 3
    invoke-interface {p0}, LV/n;->getIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/Z;->a:LV/n;

    .line 2
    .line 3
    invoke-interface {p0}, LV/n;->getKey()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
