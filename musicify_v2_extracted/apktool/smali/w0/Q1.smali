.class public final synthetic Lw0/Q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LZ0/c;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LO0/i;

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LZ0/c;Ljava/lang/String;LO0/i;JII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Q1;->a:LZ0/c;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Q1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Q1;->c:LO0/i;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/Q1;->d:J

    .line 11
    .line 12
    iput p6, p0, Lw0/Q1;->e:I

    .line 13
    .line 14
    iput p7, p0, Lw0/Q1;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    iget p1, p0, Lw0/Q1;->e:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-wide v3, p0, Lw0/Q1;->d:J

    .line 18
    .line 19
    iget v7, p0, Lw0/Q1;->f:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/Q1;->a:LZ0/c;

    .line 22
    .line 23
    iget-object v1, p0, Lw0/Q1;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, Lw0/Q1;->c:LO0/i;

    .line 26
    .line 27
    invoke-static/range {v0 .. v7}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
