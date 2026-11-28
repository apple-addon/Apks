.class public final synthetic LBa/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LBa/C;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LBa/C;Ljava/lang/String;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/l;->a:LBa/C;

    .line 5
    .line 6
    iput-object p2, p0, LBa/l;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LBa/l;->c:I

    .line 9
    .line 10
    iput p5, p0, LBa/l;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/16 p1, 0x181

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    iget v2, p0, LBa/l;->c:I

    .line 16
    .line 17
    iget v5, p0, LBa/l;->d:I

    .line 18
    .line 19
    iget-object v0, p0, LBa/l;->a:LBa/C;

    .line 20
    .line 21
    iget-object v1, p0, LBa/l;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual/range {v0 .. v5}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
