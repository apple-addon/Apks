.class public final synthetic Lm0/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:Lm0/q;

.field public final synthetic c:Z

.field public final synthetic d:Lb0/F0;

.field public final synthetic e:Lkotlin/jvm/internal/E;


# direct methods
.method public synthetic constructor <init>(Lb0/F0;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lm0/o;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput-object p4, p0, Lm0/o;->b:Lm0/q;

    .line 7
    .line 8
    iput-boolean p5, p0, Lm0/o;->c:Z

    .line 9
    .line 10
    iput-object p1, p0, Lm0/o;->d:Lb0/F0;

    .line 11
    .line 12
    iput-object p3, p0, Lm0/o;->e:Lkotlin/jvm/internal/E;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LU0/c;

    .line 2
    .line 3
    iget-boolean p1, p0, Lm0/o;->c:Z

    .line 4
    .line 5
    iget-object v0, p0, Lm0/o;->b:Lm0/q;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lm0/q;->o(Z)J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Lp0/S;->a(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    iget-object p1, p0, Lm0/o;->a:Lkotlin/jvm/internal/E;

    .line 16
    .line 17
    iput-wide v1, p1, Lkotlin/jvm/internal/E;->a:J

    .line 18
    .line 19
    iget-object p1, p0, Lm0/o;->d:Lb0/F0;

    .line 20
    .line 21
    invoke-virtual {v0, p1, v1, v2}, Lm0/q;->z(Lb0/F0;J)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lm0/o;->e:Lkotlin/jvm/internal/E;

    .line 25
    .line 26
    const-wide/16 v1, 0x0

    .line 27
    .line 28
    iput-wide v1, p0, Lkotlin/jvm/internal/E;->a:J

    .line 29
    .line 30
    const/4 p0, -0x1

    .line 31
    iput p0, v0, Lm0/q;->w:I

    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
