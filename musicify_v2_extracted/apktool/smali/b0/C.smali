.class public final synthetic Lb0/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lk0/e;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Z

.field public final synthetic d:Lz1/X;

.field public final synthetic e:Lb0/T0;

.field public final synthetic f:Lk0/d$b;

.field public final synthetic g:LQ/k;

.field public final synthetic h:LV0/i0;

.field public final synthetic j:Lw0/A5;

.field public final synthetic k:LK/p1;


# direct methods
.method public synthetic constructor <init>(Lk0/e;LO0/i;ZLz1/X;Lb0/T0;Lk0/d$b;LQ/k;LV0/i0;Lw0/A5;LK/p1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/C;->a:Lk0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/C;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lb0/C;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lb0/C;->d:Lz1/X;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/C;->e:Lb0/T0;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/C;->f:Lk0/d$b;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/C;->g:LQ/k;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/C;->h:LV0/i0;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/C;->j:Lw0/A5;

    .line 21
    .line 22
    iput-object p10, p0, Lb0/C;->k:LK/p1;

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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v11

    .line 14
    iget-object v4, p0, Lb0/C;->e:Lb0/T0;

    .line 15
    .line 16
    iget-object v8, p0, Lb0/C;->j:Lw0/A5;

    .line 17
    .line 18
    iget-object v9, p0, Lb0/C;->k:LK/p1;

    .line 19
    .line 20
    iget-object v0, p0, Lb0/C;->a:Lk0/e;

    .line 21
    .line 22
    iget-object v1, p0, Lb0/C;->b:LO0/i;

    .line 23
    .line 24
    iget-boolean v2, p0, Lb0/C;->c:Z

    .line 25
    .line 26
    iget-object v3, p0, Lb0/C;->d:Lz1/X;

    .line 27
    .line 28
    iget-object v5, p0, Lb0/C;->f:Lk0/d$b;

    .line 29
    .line 30
    iget-object v6, p0, Lb0/C;->g:LQ/k;

    .line 31
    .line 32
    iget-object v7, p0, Lb0/C;->h:LV0/i0;

    .line 33
    .line 34
    invoke-static/range {v0 .. v11}, Lb0/J;->d(Lk0/e;LO0/i;ZLz1/X;Lb0/T0;Lk0/d$b;LQ/k;LV0/i0;Lw0/A5;LK/p1;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
