.class public final synthetic Lla/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lla/m2;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lla/i2;

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lla/s;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p6, p0, Lla/s;->b:Lla/m2;

    .line 7
    .line 8
    iput-object p4, p0, Lla/s;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lla/s;->d:Lla/i2;

    .line 11
    .line 12
    iput p1, p0, Lla/s;->e:F

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const/16 p1, 0xc01

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v5, p0, Lla/s;->b:Lla/m2;

    .line 16
    .line 17
    iget-object v4, p0, Lla/s;->d:Lla/i2;

    .line 18
    .line 19
    iget v0, p0, Lla/s;->e:F

    .line 20
    .line 21
    iget-object v2, p0, Lla/s;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    iget-object v3, p0, Lla/s;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lla/I;->g(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;Lz0/n;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
