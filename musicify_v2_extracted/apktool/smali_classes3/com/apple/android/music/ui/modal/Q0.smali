.class public final synthetic Lcom/apple/android/music/ui/modal/Q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;


# direct methods
.method public synthetic constructor <init>(IILO0/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/ui/modal/Q0;->a:I

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/Q0;->b:LO0/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget v0, p0, Lcom/apple/android/music/ui/modal/Q0;->a:I

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/Q0;->b:LO0/i;

    .line 16
    .line 17
    invoke-static {p0, p1, v0, p2}, Lcom/apple/android/music/ui/modal/X0;->b(LO0/i;Lz0/n;II)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
