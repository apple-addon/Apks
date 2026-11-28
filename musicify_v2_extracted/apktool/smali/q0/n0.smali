.class public final synthetic Lq0/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JFJII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/n0;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, Lq0/n0;->b:J

    .line 7
    .line 8
    iput p4, p0, Lq0/n0;->c:F

    .line 9
    .line 10
    iput-wide p5, p0, Lq0/n0;->d:J

    .line 11
    .line 12
    iput p7, p0, Lq0/n0;->e:I

    .line 13
    .line 14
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
    const/16 p1, 0x187

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v8

    .line 15
    iget-wide v4, p0, Lq0/n0;->d:J

    .line 16
    .line 17
    iget v6, p0, Lq0/n0;->e:I

    .line 18
    .line 19
    iget-object v0, p0, Lq0/n0;->a:LO0/i;

    .line 20
    .line 21
    iget-wide v1, p0, Lq0/n0;->b:J

    .line 22
    .line 23
    iget v3, p0, Lq0/n0;->c:F

    .line 24
    .line 25
    invoke-static/range {v0 .. v8}, Lq0/o0;->a(LO0/i;JFJILz0/n;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
