.class public final synthetic Lla/c1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lla/U0;

.field public final synthetic b:J

.field public final synthetic c:LO0/i;

.field public final synthetic d:La0/g;

.field public final synthetic e:F

.field public final synthetic f:LH0/h;

.field public final synthetic g:Lb1/d;

.field public final synthetic h:Loi/a;

.field public final synthetic j:LS/T0;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lla/U0;JLO0/i;La0/g;FLH0/h;Lb1/d;Loi/a;LS/T0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/c1;->a:Lla/U0;

    .line 5
    .line 6
    iput-wide p2, p0, Lla/c1;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lla/c1;->c:LO0/i;

    .line 9
    .line 10
    iput-object p5, p0, Lla/c1;->d:La0/g;

    .line 11
    .line 12
    iput p6, p0, Lla/c1;->e:F

    .line 13
    .line 14
    iput-object p7, p0, Lla/c1;->f:LH0/h;

    .line 15
    .line 16
    iput-object p8, p0, Lla/c1;->g:Lb1/d;

    .line 17
    .line 18
    iput-object p9, p0, Lla/c1;->h:Loi/a;

    .line 19
    .line 20
    iput-object p10, p0, Lla/c1;->j:LS/T0;

    .line 21
    .line 22
    iput p11, p0, Lla/c1;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lla/c1;->k:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-object v0, p0, Lla/c1;->a:Lla/U0;

    .line 18
    .line 19
    iget-object v6, p0, Lla/c1;->f:LH0/h;

    .line 20
    .line 21
    iget-object v9, p0, Lla/c1;->j:LS/T0;

    .line 22
    .line 23
    iget-wide v1, p0, Lla/c1;->b:J

    .line 24
    .line 25
    iget-object v3, p0, Lla/c1;->c:LO0/i;

    .line 26
    .line 27
    iget-object v4, p0, Lla/c1;->d:La0/g;

    .line 28
    .line 29
    iget v5, p0, Lla/c1;->e:F

    .line 30
    .line 31
    iget-object v7, p0, Lla/c1;->g:Lb1/d;

    .line 32
    .line 33
    iget-object v8, p0, Lla/c1;->h:Loi/a;

    .line 34
    .line 35
    invoke-static/range {v0 .. v11}, Lla/n1;->c(Lla/U0;JLO0/i;La0/g;FLH0/h;Lb1/d;Loi/a;LS/T0;Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
