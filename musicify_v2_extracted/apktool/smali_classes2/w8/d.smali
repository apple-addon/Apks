.class public final Lw8/d;
.super Lw8/c;
.source "MusicApp"


# instance fields
.field public final b:Lz8/h;


# direct methods
.method public constructor <init>(Lz8/h;)V
    .locals 1

    .line 1
    const-string v0, "itemDownloadables"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lw8/c$a;->ENQUEUE:Lw8/c$a;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lw8/d;->b:Lz8/h;

    .line 12
    .line 13
    return-void
.end method
