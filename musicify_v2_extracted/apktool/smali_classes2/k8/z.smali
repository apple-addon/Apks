.class public final synthetic Lk8/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Loi/a;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ILoi/a;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/z;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/z;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lk8/z;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lk8/z;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/z;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/z;->f:Ljava/lang/String;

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
    const p1, 0x30181

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v7

    .line 16
    iget-object v4, p0, Lk8/z;->e:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v5, p0, Lk8/z;->f:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v0, p0, Lk8/z;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p0, Lk8/z;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget v2, p0, Lk8/z;->c:I

    .line 25
    .line 26
    iget-object v3, p0, Lk8/z;->d:Loi/a;

    .line 27
    .line 28
    invoke-static/range {v0 .. v7}, Lk8/B;->b(Ljava/lang/String;Ljava/lang/String;ILoi/a;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
