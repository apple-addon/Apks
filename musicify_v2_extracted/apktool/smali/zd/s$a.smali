.class public final Lzd/s$a;
.super Lvd/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lzd/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lvd/d;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lvd/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lvd/d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzd/s$a;->a:Lvd/d;

    .line 5
    .line 6
    iput-object p2, p0, Lzd/s$a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lod/c;)Lvd/d;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lzd/s$a;->a:Lvd/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lvd/d;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c()Lhd/A$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lzd/s$a;->a:Lvd/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lvd/d;->c()Lhd/A$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/s$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object v0, p2, Lmd/a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object p0, p0, Lzd/s$a;->a:Lvd/d;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lzd/s$a;->a:Lvd/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
