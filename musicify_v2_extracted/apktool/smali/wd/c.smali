.class public final Lwd/c;
.super Lwd/l;
.source "MusicApp"


# instance fields
.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lvd/b;Lod/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lwd/l;-><init>(Lvd/b;Lod/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lwd/c;->c:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lod/c;)Lvd/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lwd/l;->b:Lod/c;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lwd/c;

    .line 7
    .line 8
    iget-object v1, p0, Lwd/l;->a:Lvd/b;

    .line 9
    .line 10
    iget-object p0, p0, Lwd/c;->c:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v0, v1, p1, p0}, Lwd/c;-><init>(Lvd/b;Lod/c;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lwd/c;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lhd/A$a;
    .locals 0

    .line 1
    sget-object p0, Lhd/A$a;->EXTERNAL_PROPERTY:Lhd/A$a;

    .line 2
    .line 3
    return-object p0
.end method
