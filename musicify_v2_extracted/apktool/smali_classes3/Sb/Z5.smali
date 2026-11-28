.class public final synthetic LSb/Z5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i$a;

.field public final synthetic b:J

.field public final synthetic c:Lg8/a;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i$a;JLg8/a;Ljava/lang/String;ILoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/Z5;->a:LO0/i$a;

    .line 5
    .line 6
    iput-wide p2, p0, LSb/Z5;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LSb/Z5;->c:Lg8/a;

    .line 9
    .line 10
    iput-object p5, p0, LSb/Z5;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p6, p0, LSb/Z5;->e:I

    .line 13
    .line 14
    iput-object p7, p0, LSb/Z5;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/16 p1, 0x6001

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v8

    .line 15
    iget-object v3, p0, LSb/Z5;->c:Lg8/a;

    .line 16
    .line 17
    iget v5, p0, LSb/Z5;->e:I

    .line 18
    .line 19
    iget-object v6, p0, LSb/Z5;->f:Loi/a;

    .line 20
    .line 21
    iget-object v0, p0, LSb/Z5;->a:LO0/i$a;

    .line 22
    .line 23
    iget-wide v1, p0, LSb/Z5;->b:J

    .line 24
    .line 25
    iget-object v4, p0, LSb/Z5;->d:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static/range {v0 .. v8}, LSb/a6;->a(LO0/i$a;JLg8/a;Ljava/lang/String;ILoi/a;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
