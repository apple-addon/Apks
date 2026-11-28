.class public final synthetic Lk8/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lj8/c;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lj8/c;Loi/a;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/j1;->a:Lj8/c;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/j1;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/j1;->c:Loi/a;

    .line 9
    .line 10
    iput p4, p0, Lk8/j1;->d:I

    .line 11
    .line 12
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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    iget p2, p0, Lk8/j1;->d:I

    .line 9
    .line 10
    or-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget-object v0, p0, Lk8/j1;->a:Lj8/c;

    .line 17
    .line 18
    iget-object v1, p0, Lk8/j1;->b:Loi/a;

    .line 19
    .line 20
    iget-object p0, p0, Lk8/j1;->c:Loi/a;

    .line 21
    .line 22
    invoke-static {v0, v1, p0, p1, p2}, Lk8/k1;->a(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
