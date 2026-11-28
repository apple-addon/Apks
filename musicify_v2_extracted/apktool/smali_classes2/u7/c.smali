.class public final synthetic Lu7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Lz1/X;


# direct methods
.method public synthetic constructor <init>(IJJLz1/X;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lu7/c;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, Lu7/c;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lu7/c;->c:J

    .line 9
    .line 10
    iput-object p6, p0, Lu7/c;->d:Lz1/X;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    iget-object v5, p0, Lu7/c;->d:Lz1/X;

    .line 15
    .line 16
    iget v0, p0, Lu7/c;->a:I

    .line 17
    .line 18
    iget-wide v1, p0, Lu7/c;->b:J

    .line 19
    .line 20
    iget-wide v3, p0, Lu7/c;->c:J

    .line 21
    .line 22
    invoke-static/range {v0 .. v7}, Lu7/d;->c(IJJLz1/X;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
