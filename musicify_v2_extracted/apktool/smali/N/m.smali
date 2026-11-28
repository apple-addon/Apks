.class public final synthetic LN/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:LN/d;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Loi/q;

.field public final synthetic f:Loi/a;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLN/d;LO0/i;Loi/q;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN/m;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, LN/m;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LN/m;->c:LN/d;

    .line 9
    .line 10
    iput-object p4, p0, LN/m;->d:LO0/i;

    .line 11
    .line 12
    iput-object p5, p0, LN/m;->e:Loi/q;

    .line 13
    .line 14
    iput-object p6, p0, LN/m;->f:Loi/a;

    .line 15
    .line 16
    iput p7, p0, LN/m;->g:I

    .line 17
    .line 18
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
    iget p1, p0, LN/m;->g:I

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
    iget-object v3, p0, LN/m;->d:LO0/i;

    .line 18
    .line 19
    iget-object v5, p0, LN/m;->f:Loi/a;

    .line 20
    .line 21
    iget-object v0, p0, LN/m;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-boolean v1, p0, LN/m;->b:Z

    .line 24
    .line 25
    iget-object v2, p0, LN/m;->c:LN/d;

    .line 26
    .line 27
    iget-object v4, p0, LN/m;->e:Loi/q;

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, LN/n;->c(Ljava/lang/String;ZLN/d;LO0/i;Loi/q;Loi/a;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
