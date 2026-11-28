.class public final Lyi/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/N;


# direct methods
.method public constructor <init>(Lyi/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/M;->a:Lyi/N;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lyi/N$a;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/M;->a:Lyi/N;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lyi/N$a;-><init>(Lyi/N;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
