.class public final synthetic Lb0/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Loi/l;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/E;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/E;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/E;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LE1/L;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/E;->b:Lz0/t0;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lb0/E;->c:Lz0/t0;

    .line 9
    .line 10
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/String;

    .line 15
    .line 16
    iget-object v2, p1, LE1/L;->a:Lz1/c;

    .line 17
    .line 18
    iget-object v2, v2, Lz1/c;->b:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object p1, p1, LE1/L;->a:Lz1/c;

    .line 25
    .line 26
    iget-object v2, p1, Lz1/c;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {v0, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    iget-object p1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 34
    .line 35
    iget-object p0, p0, Lb0/E;->a:Loi/l;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
