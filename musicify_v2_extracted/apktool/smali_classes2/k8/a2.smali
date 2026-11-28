.class public final synthetic Lk8/a2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LV0/y;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;LV0/y;ILjava/lang/String;Ljava/lang/String;Loi/a;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/a2;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/a2;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/a2;->c:LV0/y;

    .line 9
    .line 10
    iput p4, p0, Lk8/a2;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lk8/a2;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/a2;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/a2;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/a2;->h:Loi/a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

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
    move-result v9

    .line 14
    iget-object v6, p0, Lk8/a2;->g:Loi/a;

    .line 15
    .line 16
    iget-object v7, p0, Lk8/a2;->h:Loi/a;

    .line 17
    .line 18
    iget-object v0, p0, Lk8/a2;->a:LO0/i;

    .line 19
    .line 20
    iget-object v1, p0, Lk8/a2;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lk8/a2;->c:LV0/y;

    .line 23
    .line 24
    iget v3, p0, Lk8/a2;->d:I

    .line 25
    .line 26
    iget-object v4, p0, Lk8/a2;->e:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v5, p0, Lk8/a2;->f:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static/range {v0 .. v9}, Lk8/c2;->a(LO0/i;Ljava/lang/String;LV0/y;ILjava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
