.class public final synthetic LH0/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LH0/h;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH0/e;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, LH0/e;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LH0/e;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, LH0/e;->d:Ljava/lang/Object;

    .line 11
    .line 12
    iput p5, p0, LH0/e;->e:I

    .line 13
    .line 14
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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LH0/e;->e:I

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    or-int/lit8 v5, p1, 0x1

    .line 16
    .line 17
    iget-object v0, p0, LH0/e;->a:LH0/h;

    .line 18
    .line 19
    iget-object v1, p0, LH0/e;->b:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v2, p0, LH0/e;->c:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v3, p0, LH0/e;->d:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual/range {v0 .. v5}, LH0/h;->a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lz0/n;I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
