.class public final Lz0/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/O;


# instance fields
.field public final synthetic a:Lz0/q;


# direct methods
.method public constructor <init>(Lz0/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/r;->a:Lz0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/r;->a:Lz0/q;

    .line 2
    .line 3
    iget v0, p0, Lz0/q;->A:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iput v0, p0, Lz0/q;->A:I

    .line 8
    .line 9
    return-void
.end method

.method public final start()V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/r;->a:Lz0/q;

    .line 2
    .line 3
    iget v0, p0, Lz0/q;->A:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iput v0, p0, Lz0/q;->A:I

    .line 8
    .line 9
    return-void
.end method
