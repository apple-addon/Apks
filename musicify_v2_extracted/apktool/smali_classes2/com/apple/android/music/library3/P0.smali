.class public final Lcom/apple/android/music/library3/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LV/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/a;

.field public final synthetic b:LF7/c;

.field public final synthetic c:LI/A0;


# direct methods
.method public constructor <init>(LF7/c;LI/A0;Lcom/apple/android/music/library2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/library3/P0;->a:Lcom/apple/android/music/library2/a;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library3/P0;->b:LF7/c;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/library3/P0;->c:LI/A0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LV/v;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/library3/P0;->c:LI/A0;

    .line 34
    .line 35
    iget-object p3, p0, Lcom/apple/android/music/library3/P0;->a:Lcom/apple/android/music/library2/a;

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/library3/P0;->b:LF7/c;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-static {p3, p0, p1, p2, v0}, Lcom/apple/android/music/library3/v0;->c(Lcom/apple/android/music/library2/a;LF7/c;LI/A0;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
