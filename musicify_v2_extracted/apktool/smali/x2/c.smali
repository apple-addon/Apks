.class public final Lx2/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx2/c$e;,
        Lx2/c$d;,
        Lx2/c$a;,
        Lx2/c$c;,
        Lx2/c$b;,
        Lx2/c$f;
    }
.end annotation


# instance fields
.field public final a:Lx2/c$e;


# direct methods
.method public constructor <init>(Lx2/c$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx2/c;->a:Lx2/c$e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/c;->a:Lx2/c$e;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
