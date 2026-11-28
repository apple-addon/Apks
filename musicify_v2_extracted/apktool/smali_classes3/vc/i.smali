.class public final synthetic Lvc/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lvc/i;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lvc/i;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lvc/i;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, Lvc/i;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lvc/i;->e:I

    .line 13
    .line 14
    iput p6, p0, Lvc/i;->f:I

    .line 15
    .line 16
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
    iget p1, p0, Lvc/i;->e:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v1, p0, Lvc/i;->b:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lvc/i;->c:Ljava/util/ArrayList;

    .line 20
    .line 21
    iget-object v3, p0, Lvc/i;->d:Ljava/lang/String;

    .line 22
    .line 23
    iget v6, p0, Lvc/i;->f:I

    .line 24
    .line 25
    iget-boolean v0, p0, Lvc/i;->a:Z

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, Lvc/k;->b(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
