.class public final synthetic LBa/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LBa/C;

.field public final synthetic b:LV/Z;

.field public final synthetic c:LH0/h;


# direct methods
.method public synthetic constructor <init>(LBa/C;LV/Z;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/f;->a:LBa/C;

    .line 5
    .line 6
    iput-object p2, p0, LBa/f;->b:LV/Z;

    .line 7
    .line 8
    iput-object p3, p0, LBa/f;->c:LH0/h;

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
    const/16 p2, 0x1b1

    .line 9
    .line 10
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    iget-object v0, p0, LBa/f;->b:LV/Z;

    .line 15
    .line 16
    iget-object v1, p0, LBa/f;->c:LH0/h;

    .line 17
    .line 18
    iget-object p0, p0, LBa/f;->a:LBa/C;

    .line 19
    .line 20
    invoke-virtual {p0, v0, v1, p1, p2}, LBa/C;->k(LV/Z;LH0/h;Lz0/n;I)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
