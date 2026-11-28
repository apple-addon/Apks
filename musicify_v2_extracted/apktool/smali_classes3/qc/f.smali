.class public final synthetic Lqc/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:LX2/s;

.field public final synthetic f:La3/m;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ZZLX2/s;La3/m;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqc/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lqc/f;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lqc/f;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lqc/f;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lqc/f;->e:LX2/s;

    .line 13
    .line 14
    iput-object p6, p0, Lqc/f;->f:La3/m;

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
    const/16 p1, 0x181

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v7

    .line 15
    iget-object v0, p0, Lqc/f;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v5, p0, Lqc/f;->f:La3/m;

    .line 18
    .line 19
    iget-object v1, p0, Lqc/f;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v2, p0, Lqc/f;->c:Z

    .line 22
    .line 23
    iget-boolean v3, p0, Lqc/f;->d:Z

    .line 24
    .line 25
    iget-object v4, p0, Lqc/f;->e:LX2/s;

    .line 26
    .line 27
    invoke-static/range {v0 .. v7}, Lqc/r;->a(Ljava/lang/String;Ljava/lang/String;ZZLX2/s;La3/m;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
