.class public final Lׅ/h00;
.super Lׅ/in1;
.source "_"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public final d:J

.field public final e:J

.field public final f:I

.field public final g:Ljava/lang/String;

.field public final h:Lׅ/ka1;

.field public i:J

.field public j:Z

.field public final с:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/net/Uri;[Lׅ/ai1;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJILjava/lang/String;)V
    .locals 6

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v3, v0, [[Ljava/lang/String;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    if-ge v2, v0, :cond_0

    .line 7
    .line 8
    aput-object p3, v3, v2

    .line 9
    .line 10
    add-int/lit8 v2, v2, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-nez p6, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    new-array v0, v0, [I

    .line 17
    .line 18
    const/4 v2, 0x3

    .line 19
    aput v2, v0, v1

    .line 20
    .line 21
    :goto_1
    move-object v5, v0

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    goto :goto_1

    .line 25
    :goto_2
    const/4 v4, 0x1

    .line 26
    move-object v0, p0

    .line 27
    move-object v1, p1

    .line 28
    move-object v2, p2

    .line 29
    invoke-direct/range {v0 .. v5}, Lׅ/in1;-><init>(Landroid/net/Uri;[Lׅ/ai1;[[Ljava/lang/String;Z[I)V

    .line 30
    .line 31
    .line 32
    iput-object p4, p0, Lׅ/h00;->с:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p5, p0, Lׅ/h00;->a:Ljava/lang/String;

    .line 35
    .line 36
    iput-boolean p6, p0, Lׅ/h00;->b:Z

    .line 37
    .line 38
    iput-wide p7, p0, Lׅ/h00;->d:J

    .line 39
    .line 40
    move-wide v1, p9

    .line 41
    iput-wide v1, p0, Lׅ/h00;->e:J

    .line 42
    .line 43
    move/from16 v1, p11

    .line 44
    .line 45
    iput v1, p0, Lׅ/h00;->f:I

    .line 46
    .line 47
    move-object/from16 v1, p12

    .line 48
    .line 49
    iput-object v1, p0, Lׅ/h00;->g:Ljava/lang/String;

    .line 50
    .line 51
    new-instance v1, Lׅ/О;

    .line 52
    .line 53
    const/16 v2, 0xa

    .line 54
    .line 55
    invoke-direct {v1, v2, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, p0, Lׅ/h00;->h:Lׅ/ka1;

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final X()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/h00;->с:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
