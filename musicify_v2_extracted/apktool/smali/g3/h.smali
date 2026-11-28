.class public final synthetic Lg3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LX2/s;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LH0/h;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LX2/s;IILH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg3/h;->a:LX2/s;

    .line 5
    .line 6
    iput p2, p0, Lg3/h;->b:I

    .line 7
    .line 8
    iput p3, p0, Lg3/h;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lg3/h;->d:LH0/h;

    .line 11
    .line 12
    iput p6, p0, Lg3/h;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const/16 p1, 0xc01

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v3, p0, Lg3/h;->d:LH0/h;

    .line 16
    .line 17
    iget v6, p0, Lg3/h;->e:I

    .line 18
    .line 19
    iget-object v0, p0, Lg3/h;->a:LX2/s;

    .line 20
    .line 21
    iget v1, p0, Lg3/h;->b:I

    .line 22
    .line 23
    iget v2, p0, Lg3/h;->c:I

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
