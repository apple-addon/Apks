.class public final synthetic LSb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LU0/d;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LO0/i;

.field public final synthetic f:LSb/U4;

.field public final synthetic g:LV0/y;

.field public final synthetic h:LO1/h;

.field public final synthetic j:La0/g;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LU0/d;Loi/a;Ljava/lang/String;Ljava/lang/String;LO0/i;LSb/U4;LV0/y;LO1/h;La0/g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/a;->a:LU0/d;

    .line 5
    .line 6
    iput-object p2, p0, LSb/a;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LSb/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/a;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LSb/a;->e:LO0/i;

    .line 13
    .line 14
    iput-object p6, p0, LSb/a;->f:LSb/U4;

    .line 15
    .line 16
    iput-object p7, p0, LSb/a;->g:LV0/y;

    .line 17
    .line 18
    iput-object p8, p0, LSb/a;->h:LO1/h;

    .line 19
    .line 20
    iput-object p9, p0, LSb/a;->j:La0/g;

    .line 21
    .line 22
    iput p10, p0, LSb/a;->k:I

    .line 23
    .line 24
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
    iget p1, p0, LSb/a;->k:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget-object v0, p0, LSb/a;->a:LU0/d;

    .line 18
    .line 19
    iget-object v7, p0, LSb/a;->h:LO1/h;

    .line 20
    .line 21
    iget-object v8, p0, LSb/a;->j:La0/g;

    .line 22
    .line 23
    iget-object v1, p0, LSb/a;->b:Loi/a;

    .line 24
    .line 25
    iget-object v2, p0, LSb/a;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v3, p0, LSb/a;->d:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v4, p0, LSb/a;->e:LO0/i;

    .line 30
    .line 31
    iget-object v5, p0, LSb/a;->f:LSb/U4;

    .line 32
    .line 33
    iget-object v6, p0, LSb/a;->g:LV0/y;

    .line 34
    .line 35
    invoke-static/range {v0 .. v10}, LSb/d;->a(LU0/d;Loi/a;Ljava/lang/String;Ljava/lang/String;LO0/i;LSb/U4;LV0/y;LO1/h;La0/g;Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
