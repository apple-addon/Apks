.class public final synthetic LSb/P5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LSb/X5;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LSb/X5;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/P5;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/P5;->b:LSb/X5;

    .line 7
    .line 8
    iput p4, p0, LSb/P5;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    iget-object v0, p0, LSb/P5;->b:LSb/X5;

    .line 14
    .line 15
    iget v1, p0, LSb/P5;->c:I

    .line 16
    .line 17
    iget-object p0, p0, LSb/P5;->a:LO0/i;

    .line 18
    .line 19
    invoke-static {p0, v0, p1, p2, v1}, LSb/W5;->d(LO0/i;LSb/X5;Lz0/n;II)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
