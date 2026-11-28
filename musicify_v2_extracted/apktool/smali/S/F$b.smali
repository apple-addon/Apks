.class public final LS/F$b;
.super LS/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LO0/e$a;


# direct methods
.method public constructor <init>(LO0/e$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/F$b;->a:LO0/e$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILO1/n;Lm1/y0;I)I
    .locals 0

    .line 1
    iget p3, p3, Lm1/y0;->a:I

    .line 2
    .line 3
    iget-object p0, p0, LS/F$b;->a:LO0/e$a;

    .line 4
    .line 5
    invoke-virtual {p0, p3, p1, p2}, LO0/e$a;->a(IILO1/n;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, LS/F$b;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, LS/F$b;

    .line 10
    .line 11
    iget-object p0, p0, LS/F$b;->a:LO0/e$a;

    .line 12
    .line 13
    iget-object p1, p1, LS/F$b;->a:LO0/e$a;

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_2

    .line 20
    .line 21
    :goto_0
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LS/F$b;->a:LO0/e$a;

    .line 2
    .line 3
    iget p0, p0, LO0/e$a;->a:F

    .line 4
    .line 5
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "HorizontalCrossAxisAlignment(horizontal="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LS/F$b;->a:LO0/e$a;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
