.class public final synthetic LSb/Y5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:Lg8/a;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/a;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JLg8/a;Ljava/lang/String;Ljava/lang/String;IILoi/a;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/Y5;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, LSb/Y5;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LSb/Y5;->c:Lg8/a;

    .line 9
    .line 10
    iput-object p5, p0, LSb/Y5;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p6, p0, LSb/Y5;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput p7, p0, LSb/Y5;->f:I

    .line 15
    .line 16
    iput p8, p0, LSb/Y5;->g:I

    .line 17
    .line 18
    iput-object p9, p0, LSb/Y5;->h:Loi/a;

    .line 19
    .line 20
    iput-object p10, p0, LSb/Y5;->j:Loi/a;

    .line 21
    .line 22
    iput p12, p0, LSb/Y5;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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
    const p1, 0x1b0001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v11

    .line 16
    iget-object v9, p0, LSb/Y5;->j:Loi/a;

    .line 17
    .line 18
    iget v12, p0, LSb/Y5;->k:I

    .line 19
    .line 20
    iget-object v0, p0, LSb/Y5;->a:LO0/i;

    .line 21
    .line 22
    iget-wide v1, p0, LSb/Y5;->b:J

    .line 23
    .line 24
    iget-object v3, p0, LSb/Y5;->c:Lg8/a;

    .line 25
    .line 26
    iget-object v4, p0, LSb/Y5;->d:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v5, p0, LSb/Y5;->e:Ljava/lang/String;

    .line 29
    .line 30
    iget v6, p0, LSb/Y5;->f:I

    .line 31
    .line 32
    iget v7, p0, LSb/Y5;->g:I

    .line 33
    .line 34
    iget-object v8, p0, LSb/Y5;->h:Loi/a;

    .line 35
    .line 36
    invoke-static/range {v0 .. v12}, LSb/a6;->b(LO0/i;JLg8/a;Ljava/lang/String;Ljava/lang/String;IILoi/a;Loi/a;Lz0/n;II)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
