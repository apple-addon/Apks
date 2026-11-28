.class public final synthetic Lhb/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:LV0/y;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/a;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lhb/f;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lhb/f;->c:LV0/y;

    .line 9
    .line 10
    iput-object p4, p0, Lhb/f;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lhb/f;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-boolean p6, p0, Lhb/f;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lhb/f;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lhb/f;->h:Loi/a;

    .line 19
    .line 20
    iput p10, p0, Lhb/f;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    iget-object v7, p0, Lhb/f;->h:Loi/a;

    .line 15
    .line 16
    iget v10, p0, Lhb/f;->j:I

    .line 17
    .line 18
    iget-object v0, p0, Lhb/f;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget v1, p0, Lhb/f;->b:I

    .line 21
    .line 22
    iget-object v2, p0, Lhb/f;->c:LV0/y;

    .line 23
    .line 24
    iget-object v3, p0, Lhb/f;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, Lhb/f;->e:Ljava/lang/String;

    .line 27
    .line 28
    iget-boolean v5, p0, Lhb/f;->f:Z

    .line 29
    .line 30
    iget-object v6, p0, Lhb/f;->g:Loi/a;

    .line 31
    .line 32
    invoke-static/range {v0 .. v10}, Lhb/j;->a(Ljava/lang/String;ILV0/y;Ljava/lang/String;Ljava/lang/String;ZLoi/a;Loi/a;Lz0/n;II)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
