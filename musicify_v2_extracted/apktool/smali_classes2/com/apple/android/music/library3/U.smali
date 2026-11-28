.class public final synthetic Lcom/apple/android/music/library3/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/library3/U;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LV/x;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    const-string p2, "$this$itemsIndexed"

    .line 11
    .line 12
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p1, "<unused var>"

    .line 16
    .line 17
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/16 p1, 0xc

    .line 21
    .line 22
    iget p0, p0, Lcom/apple/android/music/library3/U;->a:I

    .line 23
    .line 24
    div-int/2addr p1, p0

    .line 25
    invoke-static {p1}, LGj/a;->b(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide p0

    .line 29
    new-instance p2, LV/c;

    .line 30
    .line 31
    invoke-direct {p2, p0, p1}, LV/c;-><init>(J)V

    .line 32
    .line 33
    .line 34
    return-object p2
.end method
