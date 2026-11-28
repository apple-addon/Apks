.class public final Lyi/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/J;


# direct methods
.method public constructor <init>(Lyi/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/I;->a:Lyi/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lyi/J$a;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/I;->a:Lyi/J;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lyi/J$a;-><init>(Lyi/J;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
