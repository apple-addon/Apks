.class public Ll3/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll3/c$a;,
        Ll3/c$b;
    }
.end annotation


# static fields
.field public static final c:Ll3/c;

.field public static final d:Ll3/c;

.field public static final e:Ll3/c;

.field public static final f:Ll3/c;

.field public static final g:Ll3/c;

.field public static final h:Ll3/c;

.field public static final i:Ll3/c;

.field public static final j:Ll3/c;

.field public static final k:Ll3/c;


# instance fields
.field public a:Ll3/c$a;

.field public b:Ll3/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ll3/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll3/c;->c:Ll3/c;

    .line 8
    .line 9
    new-instance v0, Ll3/c;

    .line 10
    .line 11
    sget-object v2, Ll3/c$a;->a:Ll3/c$a;

    .line 12
    .line 13
    invoke-direct {v0, v2, v1}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Ll3/c;->d:Ll3/c;

    .line 17
    .line 18
    new-instance v0, Ll3/c;

    .line 19
    .line 20
    sget-object v1, Ll3/c$a;->f:Ll3/c$a;

    .line 21
    .line 22
    sget-object v2, Ll3/c$b;->a:Ll3/c$b;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Ll3/c;->e:Ll3/c;

    .line 28
    .line 29
    new-instance v0, Ll3/c;

    .line 30
    .line 31
    sget-object v3, Ll3/c$a;->b:Ll3/c$a;

    .line 32
    .line 33
    invoke-direct {v0, v3, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Ll3/c;->f:Ll3/c;

    .line 37
    .line 38
    new-instance v0, Ll3/c;

    .line 39
    .line 40
    sget-object v4, Ll3/c$a;->j:Ll3/c$a;

    .line 41
    .line 42
    invoke-direct {v0, v4, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Ll3/c;->g:Ll3/c;

    .line 46
    .line 47
    new-instance v0, Ll3/c;

    .line 48
    .line 49
    sget-object v4, Ll3/c$a;->c:Ll3/c$a;

    .line 50
    .line 51
    invoke-direct {v0, v4, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Ll3/c;->h:Ll3/c;

    .line 55
    .line 56
    new-instance v0, Ll3/c;

    .line 57
    .line 58
    sget-object v4, Ll3/c$a;->i:Ll3/c$a;

    .line 59
    .line 60
    invoke-direct {v0, v4, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Ll3/c;->i:Ll3/c;

    .line 64
    .line 65
    new-instance v0, Ll3/c;

    .line 66
    .line 67
    sget-object v2, Ll3/c$b;->b:Ll3/c$b;

    .line 68
    .line 69
    invoke-direct {v0, v1, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 70
    .line 71
    .line 72
    sput-object v0, Ll3/c;->j:Ll3/c;

    .line 73
    .line 74
    new-instance v0, Ll3/c;

    .line 75
    .line 76
    invoke-direct {v0, v3, v2}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Ll3/c;->k:Ll3/c;

    .line 80
    .line 81
    return-void
.end method

.method public constructor <init>(Ll3/c$a;Ll3/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll3/c;->a:Ll3/c$a;

    .line 5
    .line 6
    iput-object p2, p0, Ll3/c;->b:Ll3/c$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ll3/c$a;
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/c;->a:Ll3/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ll3/c$b;
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/c;->b:Ll3/c$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eq v2, v3, :cond_2

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    check-cast p1, Ll3/c;

    .line 21
    .line 22
    iget-object v2, p0, Ll3/c;->a:Ll3/c$a;

    .line 23
    .line 24
    iget-object v3, p1, Ll3/c;->a:Ll3/c$a;

    .line 25
    .line 26
    if-eq v2, v3, :cond_3

    .line 27
    .line 28
    return v1

    .line 29
    :cond_3
    iget-object v2, p0, Ll3/c;->b:Ll3/c$b;

    .line 30
    .line 31
    iget-object p1, p1, Ll3/c;->b:Ll3/c$b;

    .line 32
    .line 33
    if-eq v2, p1, :cond_4

    .line 34
    .line 35
    return v1

    .line 36
    :cond_4
    return v0
.end method
