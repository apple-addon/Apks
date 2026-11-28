.class public final synthetic Lcom/apple/android/music/library3/j;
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
    iput p1, p0, Lcom/apple/android/music/library3/j;->a:I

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
    sget p2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 11
    .line 12
    const-string p2, "$this$itemsIndexed"

    .line 13
    .line 14
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "<unused var>"

    .line 18
    .line 19
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/16 p1, 0xc

    .line 23
    .line 24
    iget p0, p0, Lcom/apple/android/music/library3/j;->a:I

    .line 25
    .line 26
    div-int/2addr p1, p0

    .line 27
    invoke-static {p1}, LGj/a;->b(I)J

    .line 28
    .line 29
    .line 30
    move-result-wide p0

    .line 31
    new-instance p2, LV/c;

    .line 32
    .line 33
    invoke-direct {p2, p0, p1}, LV/c;-><init>(J)V

    .line 34
    .line 35
    .line 36
    return-object p2
.end method
