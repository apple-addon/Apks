.class public final synthetic Lla/Z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:J

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lz1/c;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/Z0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lla/Z0;->b:Lz1/c;

    .line 7
    .line 8
    iput-wide p3, p0, Lla/Z0;->c:J

    .line 9
    .line 10
    iput p5, p0, Lla/Z0;->d:I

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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lla/Z0;->d:I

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
    iget-object v0, p0, Lla/Z0;->a:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v1, p0, Lla/Z0;->b:Lz1/c;

    .line 20
    .line 21
    iget-wide v2, p0, Lla/Z0;->c:J

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lla/n1;->f(Ljava/lang/String;Lz1/c;JLz0/n;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
