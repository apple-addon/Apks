.class public final LFj/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFj/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LFj/i<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lgi/h;


# direct methods
.method public constructor <init>(Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lgi/h;

    .line 5
    .line 6
    iput-object p1, p0, LFj/l;->a:Lgi/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LFj/l;->a:Lgi/h;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/q;->l(Loi/p;)LFj/j;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
