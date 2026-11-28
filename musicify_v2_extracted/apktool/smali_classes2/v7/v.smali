.class public final synthetic Lv7/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz1/X;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lz1/X;ZZZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/v;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/v;->b:Lz1/X;

    .line 7
    .line 8
    iput-boolean p3, p0, Lv7/v;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lv7/v;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lv7/v;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    move-result v6

    .line 14
    iget-object v0, p0, Lv7/v;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v1, p0, Lv7/v;->b:Lz1/X;

    .line 17
    .line 18
    iget-boolean v3, p0, Lv7/v;->d:Z

    .line 19
    .line 20
    iget-boolean v4, p0, Lv7/v;->e:Z

    .line 21
    .line 22
    iget-boolean v2, p0, Lv7/v;->c:Z

    .line 23
    .line 24
    invoke-static/range {v0 .. v6}, Lv7/E;->f(Ljava/lang/String;Lz1/X;ZZZLz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
