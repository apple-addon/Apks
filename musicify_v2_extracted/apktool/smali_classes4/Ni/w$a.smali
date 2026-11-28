.class public final synthetic LNi/w$a;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNi/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Ldj/c;",
        "LNi/F;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LNi/w$a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LNi/w$a;

    .line 2
    .line 3
    const-string v4, "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;"

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    const/4 v1, 0x1

    .line 7
    const-class v2, LNi/u;

    .line 8
    .line 9
    const-string v3, "getDefaultReportLevelForAnnotation"

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LNi/w$a;->a:LNi/w$a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ldj/c;

    .line 2
    .line 3
    const-string p0, "p0"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, LNi/u;->a:Ldj/c;

    .line 9
    .line 10
    sget-object p0, LNi/D;->a:LNi/D$a;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object p0, LNi/D$a;->b:LNi/E;

    .line 16
    .line 17
    new-instance v0, Lai/j;

    .line 18
    .line 19
    const/16 v1, 0x14

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x7

    .line 23
    invoke-direct {v0, v2, v3, v1}, Lai/j;-><init>(III)V

    .line 24
    .line 25
    .line 26
    const-string v1, "configuredReportLevels"

    .line 27
    .line 28
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LNi/E;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Ltj/c$j;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ltj/c$j;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, LNi/F;

    .line 40
    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_0
    sget-object p0, LNi/u;->c:LNi/E;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, LNi/E;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Ltj/c$j;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Ltj/c$j;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, LNi/v;

    .line 58
    .line 59
    if-nez p0, :cond_1

    .line 60
    .line 61
    sget-object p0, LNi/F;->IGNORE:LNi/F;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_1
    iget-object p1, p0, LNi/v;->b:Lai/j;

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    iget p1, p1, Lai/j;->d:I

    .line 69
    .line 70
    iget v0, v0, Lai/j;->d:I

    .line 71
    .line 72
    sub-int/2addr p1, v0

    .line 73
    if-gtz p1, :cond_2

    .line 74
    .line 75
    iget-object p0, p0, LNi/v;->c:LNi/F;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_2
    iget-object p0, p0, LNi/v;->a:LNi/F;

    .line 79
    .line 80
    return-object p0
.end method
