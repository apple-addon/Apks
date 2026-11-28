.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment;->w1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;->c:Lz0/t0;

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
    sget p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;->c:Lz0/t0;

    .line 36
    .line 37
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    .line 42
    .line 43
    iget-object p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    iget-boolean p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$e;->a:Z

    .line 47
    .line 48
    invoke-static {p1, p0, p3, p2, v0}, LSb/t2;->a(Lcom/apple/android/music/library/model/LibraryState;ZLN8/q;Lz0/n;I)V

    .line 49
    .line 50
    .line 51
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
