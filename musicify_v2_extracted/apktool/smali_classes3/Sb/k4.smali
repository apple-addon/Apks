.class public final synthetic LSb/k4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lg8/a;

.field public final synthetic c:J

.field public final synthetic d:La0/g;

.field public final synthetic e:F

.field public final synthetic f:LS/T0;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lg8/a;JLa0/g;FLS/T0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LSb/k4;->b:Lg8/a;

    .line 7
    .line 8
    iput-wide p3, p0, LSb/k4;->c:J

    .line 9
    .line 10
    iput-object p5, p0, LSb/k4;->d:La0/g;

    .line 11
    .line 12
    iput p6, p0, LSb/k4;->e:F

    .line 13
    .line 14
    iput-object p7, p0, LSb/k4;->f:LS/T0;

    .line 15
    .line 16
    iput p8, p0, LSb/k4;->g:I

    .line 17
    .line 18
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
    iget p1, p0, LSb/k4;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget v5, p0, LSb/k4;->e:F

    .line 18
    .line 19
    iget-object v6, p0, LSb/k4;->f:LS/T0;

    .line 20
    .line 21
    iget-object v0, p0, LSb/k4;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p0, LSb/k4;->b:Lg8/a;

    .line 24
    .line 25
    iget-wide v2, p0, LSb/k4;->c:J

    .line 26
    .line 27
    iget-object v4, p0, LSb/k4;->d:La0/g;

    .line 28
    .line 29
    invoke-static/range {v0 .. v8}, LSb/l4;->b(Ljava/lang/String;Lg8/a;JLa0/g;FLS/T0;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
