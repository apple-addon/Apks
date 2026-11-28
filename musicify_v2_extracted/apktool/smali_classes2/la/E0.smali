.class public final synthetic Lla/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lla/v0;

.field public final synthetic b:J

.field public final synthetic c:Lla/i2;

.field public final synthetic d:LO0/i;

.field public final synthetic e:F

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lla/v0;JLla/i2;LO0/i;FI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/E0;->a:Lla/v0;

    .line 5
    .line 6
    iput-wide p2, p0, Lla/E0;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lla/E0;->c:Lla/i2;

    .line 9
    .line 10
    iput-object p5, p0, Lla/E0;->d:LO0/i;

    .line 11
    .line 12
    iput p6, p0, Lla/E0;->e:F

    .line 13
    .line 14
    iput p7, p0, Lla/E0;->f:I

    .line 15
    .line 16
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
    iget p1, p0, Lla/E0;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v4, p0, Lla/E0;->d:LO0/i;

    .line 18
    .line 19
    iget v5, p0, Lla/E0;->e:F

    .line 20
    .line 21
    iget-object v0, p0, Lla/E0;->a:Lla/v0;

    .line 22
    .line 23
    iget-wide v1, p0, Lla/E0;->b:J

    .line 24
    .line 25
    iget-object v3, p0, Lla/E0;->c:Lla/i2;

    .line 26
    .line 27
    invoke-static/range {v0 .. v7}, Lla/T0;->c(Lla/v0;JLla/i2;LO0/i;FLz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
