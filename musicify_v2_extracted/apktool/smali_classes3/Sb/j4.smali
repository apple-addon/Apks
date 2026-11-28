.class public final synthetic LSb/j4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lg8/a;

.field public final synthetic b:J

.field public final synthetic c:La0/g;

.field public final synthetic d:F

.field public final synthetic e:LS/T0;


# direct methods
.method public synthetic constructor <init>(Lg8/a;JLa0/g;FLS/T0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/j4;->a:Lg8/a;

    .line 5
    .line 6
    iput-wide p2, p0, LSb/j4;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LSb/j4;->c:La0/g;

    .line 9
    .line 10
    iput p5, p0, LSb/j4;->d:F

    .line 11
    .line 12
    iput-object p6, p0, LSb/j4;->e:LS/T0;

    .line 13
    .line 14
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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    iget v4, p0, LSb/j4;->d:F

    .line 15
    .line 16
    iget-object v5, p0, LSb/j4;->e:LS/T0;

    .line 17
    .line 18
    iget-object v0, p0, LSb/j4;->a:Lg8/a;

    .line 19
    .line 20
    iget-wide v1, p0, LSb/j4;->b:J

    .line 21
    .line 22
    iget-object v3, p0, LSb/j4;->c:La0/g;

    .line 23
    .line 24
    invoke-static/range {v0 .. v7}, LSb/l4;->c(Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
