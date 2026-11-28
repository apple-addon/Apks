.class public final synthetic LSb/G0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LO0/i;ZIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/G0;->a:LO0/i;

    .line 5
    .line 6
    iput-boolean p2, p0, LSb/G0;->b:Z

    .line 7
    .line 8
    iput p3, p0, LSb/G0;->c:I

    .line 9
    .line 10
    iput p4, p0, LSb/G0;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x7

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget v2, p0, LSb/G0;->c:I

    .line 15
    .line 16
    iget v3, p0, LSb/G0;->d:I

    .line 17
    .line 18
    iget-object v0, p0, LSb/G0;->a:LO0/i;

    .line 19
    .line 20
    iget-boolean v1, p0, LSb/G0;->b:Z

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, LSb/I0;->a(LO0/i;ZIILz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
