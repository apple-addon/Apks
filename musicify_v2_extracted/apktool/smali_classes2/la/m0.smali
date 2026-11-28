.class public final synthetic Lla/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lla/v0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LSb/R2;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/l;

.field public final synthetic f:F

.field public final synthetic g:F

.field public final synthetic h:Lm1/k;

.field public final synthetic j:LO0/i;


# direct methods
.method public synthetic constructor <init>(Lla/v0;Ljava/lang/String;LSb/R2;Loi/a;Loi/l;FFLm1/k;LO0/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/m0;->a:Lla/v0;

    .line 5
    .line 6
    iput-object p2, p0, Lla/m0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lla/m0;->c:LSb/R2;

    .line 9
    .line 10
    iput-object p4, p0, Lla/m0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lla/m0;->e:Loi/l;

    .line 13
    .line 14
    iput p6, p0, Lla/m0;->f:F

    .line 15
    .line 16
    iput p7, p0, Lla/m0;->g:F

    .line 17
    .line 18
    iput-object p8, p0, Lla/m0;->h:Lm1/k;

    .line 19
    .line 20
    iput-object p9, p0, Lla/m0;->j:LO0/i;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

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
    move-result v10

    .line 14
    iget-object v2, p0, Lla/m0;->c:LSb/R2;

    .line 15
    .line 16
    iget-object v7, p0, Lla/m0;->h:Lm1/k;

    .line 17
    .line 18
    iget-object v8, p0, Lla/m0;->j:LO0/i;

    .line 19
    .line 20
    iget-object v0, p0, Lla/m0;->a:Lla/v0;

    .line 21
    .line 22
    iget-object v1, p0, Lla/m0;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lla/m0;->d:Loi/a;

    .line 25
    .line 26
    iget-object v4, p0, Lla/m0;->e:Loi/l;

    .line 27
    .line 28
    iget v5, p0, Lla/m0;->f:F

    .line 29
    .line 30
    iget v6, p0, Lla/m0;->g:F

    .line 31
    .line 32
    invoke-static/range {v0 .. v10}, Lla/p0;->c(Lla/v0;Ljava/lang/String;LSb/R2;Loi/a;Loi/l;FFLm1/k;LO0/i;Lz0/n;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
