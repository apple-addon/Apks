.class public final LS/F$a;
.super LS/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LS/a$a;


# direct methods
.method public constructor <init>(LS/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/F$a;->a:LS/a$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILO1/n;Lm1/y0;I)I
    .locals 1

    .line 1
    iget-object p0, p0, LS/F$a;->a:LS/a$a;

    .line 2
    .line 3
    iget-object p0, p0, LS/a$a;->a:Lm1/o;

    .line 4
    .line 5
    invoke-interface {p3, p0}, Lm1/e0;->h(Lm1/a;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/high16 v0, -0x80000000

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    sub-int/2addr p4, p0

    .line 14
    sget-object p0, LO1/n;->Rtl:LO1/n;

    .line 15
    .line 16
    if-ne p2, p0, :cond_0

    .line 17
    .line 18
    iget p0, p3, Lm1/y0;->a:I

    .line 19
    .line 20
    sub-int/2addr p1, p0

    .line 21
    sub-int/2addr p1, p4

    .line 22
    return p1

    .line 23
    :cond_0
    return p4

    .line 24
    :cond_1
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public final b(Lm1/y0;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LS/F$a;->a:LS/a$a;

    .line 2
    .line 3
    iget-object p0, p0, LS/a$a;->a:Lm1/o;

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lm1/e0;->h(Lm1/a;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
