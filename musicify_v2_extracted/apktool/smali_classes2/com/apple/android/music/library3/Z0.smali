.class public final Lcom/apple/android/music/library3/Z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "LV/x;",
        "Ljava/lang/Integer;",
        "LV/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library3/U;

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/U;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/Z0;->a:Lcom/apple/android/music/library3/U;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/Z0;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LV/x;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library3/Z0;->b:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library3/Z0;->a:Lcom/apple/android/music/library3/U;

    .line 20
    .line 21
    invoke-virtual {p0, p1, v0, p2}, Lcom/apple/android/music/library3/U;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LV/c;

    .line 26
    .line 27
    new-instance p1, LV/c;

    .line 28
    .line 29
    iget-wide v0, p0, LV/c;->a:J

    .line 30
    .line 31
    invoke-direct {p1, v0, v1}, LV/c;-><init>(J)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method
