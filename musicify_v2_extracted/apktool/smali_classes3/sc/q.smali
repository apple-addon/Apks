.class public final Lsc/q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final f:Lsc/q;


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:LV0/y;

.field public final e:LV0/y;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lsc/q;

    .line 2
    .line 3
    sget-wide v1, Lbc/h;->t0:J

    .line 4
    .line 5
    sget-wide v3, Lbc/h;->v0:J

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    move-wide v5, v1

    .line 10
    invoke-direct/range {v0 .. v8}, Lsc/q;-><init>(JJJLV0/y;LV0/y;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lsc/q;->f:Lsc/q;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(JJJLV0/y;LV0/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lsc/q;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, Lsc/q;->b:J

    .line 7
    .line 8
    iput-wide p5, p0, Lsc/q;->c:J

    .line 9
    .line 10
    iput-object p7, p0, Lsc/q;->d:LV0/y;

    .line 11
    .line 12
    iput-object p8, p0, Lsc/q;->e:LV0/y;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lsc/q;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lsc/q;

    .line 12
    .line 13
    iget-wide v3, p1, Lsc/q;->a:J

    .line 14
    .line 15
    iget-wide v5, p0, Lsc/q;->a:J

    .line 16
    .line 17
    invoke-static {v5, v6, v3, v4}, LV0/y;->c(JJ)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-wide v3, p0, Lsc/q;->b:J

    .line 25
    .line 26
    iget-wide v5, p1, Lsc/q;->b:J

    .line 27
    .line 28
    invoke-static {v3, v4, v5, v6}, LV0/y;->c(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-wide v3, p0, Lsc/q;->c:J

    .line 36
    .line 37
    iget-wide v5, p1, Lsc/q;->c:J

    .line 38
    .line 39
    invoke-static {v3, v4, v5, v6}, LV0/y;->c(JJ)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lsc/q;->d:LV0/y;

    .line 47
    .line 48
    iget-object v3, p1, Lsc/q;->d:LV0/y;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object p0, p0, Lsc/q;->e:LV0/y;

    .line 58
    .line 59
    iget-object p1, p1, Lsc/q;->e:LV0/y;

    .line 60
    .line 61
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, Lsc/q;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-wide v2, p0, Lsc/q;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-wide v2, p0, Lsc/q;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v2, 0x0

    .line 25
    iget-object v3, p0, Lsc/q;->d:LV0/y;

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    move v3, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-wide v3, v3, LV0/y;->a:J

    .line 32
    .line 33
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :goto_0
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v1

    .line 39
    iget-object p0, p0, Lsc/q;->e:LV0/y;

    .line 40
    .line 41
    if-nez p0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget-wide v1, p0, LV0/y;->a:J

    .line 45
    .line 46
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_1
    add-int/2addr v0, v2

    .line 51
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-wide v0, p0, Lsc/q;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LV0/y;->i(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lsc/q;->b:J

    .line 8
    .line 9
    invoke-static {v1, v2}, LV0/y;->i(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-wide v2, p0, Lsc/q;->c:J

    .line 14
    .line 15
    invoke-static {v2, v3}, LV0/y;->i(J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "WidgetPreviewColors(primaryText="

    .line 20
    .line 21
    const-string v4, ", secondaryText="

    .line 22
    .line 23
    const-string v5, ", accent="

    .line 24
    .line 25
    invoke-static {v3, v0, v4, v1, v5}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ", background="

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lsc/q;->d:LV0/y;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, ", shield="

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lsc/q;->e:LV0/y;

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p0, ")"

    .line 53
    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method
