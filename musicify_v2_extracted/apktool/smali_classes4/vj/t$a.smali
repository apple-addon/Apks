.class public abstract enum Lvj/t$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvj/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvj/t$a$a;,
        Lvj/t$a$b;,
        Lvj/t$a$c;,
        Lvj/t$a$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lvj/t$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lvj/t$a;

.field public static final enum ACCEPT_NULL:Lvj/t$a;

.field public static final enum NOT_NULL:Lvj/t$a;

.field public static final enum START:Lvj/t$a;

.field public static final enum UNKNOWN:Lvj/t$a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lvj/t$a$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lvj/t$a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvj/t$a;->START:Lvj/t$a;

    .line 7
    .line 8
    new-instance v1, Lvj/t$a$a;

    .line 9
    .line 10
    invoke-direct {v1}, Lvj/t$a$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lvj/t$a;->ACCEPT_NULL:Lvj/t$a;

    .line 14
    .line 15
    new-instance v2, Lvj/t$a$d;

    .line 16
    .line 17
    invoke-direct {v2}, Lvj/t$a$d;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v2, Lvj/t$a;->UNKNOWN:Lvj/t$a;

    .line 21
    .line 22
    new-instance v3, Lvj/t$a$b;

    .line 23
    .line 24
    invoke-direct {v3}, Lvj/t$a$b;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v3, Lvj/t$a;->NOT_NULL:Lvj/t$a;

    .line 28
    .line 29
    const/4 v4, 0x4

    .line 30
    new-array v4, v4, [Lvj/t$a;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    aput-object v0, v4, v5

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v4, v0

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    aput-object v2, v4, v0

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    aput-object v3, v4, v0

    .line 43
    .line 44
    sput-object v4, Lvj/t$a;->$VALUES:[Lvj/t$a;

    .line 45
    .line 46
    invoke-static {v4}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lvj/t$a;->$ENTRIES:Lhi/a;

    .line 51
    .line 52
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static e(Luj/o0;)Lvj/t$a;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lvj/t$a;->ACCEPT_NULL:Lvj/t$a;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    instance-of v0, p0, Luj/n;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    move-object v0, p0

    .line 20
    check-cast v0, Luj/n;

    .line 21
    .line 22
    iget-object v0, v0, Luj/n;->b:Luj/H;

    .line 23
    .line 24
    instance-of v0, v0, Luj/Q;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-object p0, Lvj/t$a;->NOT_NULL:Lvj/t$a;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    instance-of v0, p0, Luj/Q;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget-object p0, Lvj/t$a;->UNKNOWN:Lvj/t$a;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_2
    const/4 v0, 0x0

    .line 39
    const/16 v1, 0x18

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static {v0, v2, v2, v1}, Lvj/a;->a(ZLvj/e;Lvj/g$a;I)Luj/X;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p0}, LL0/a;->r(Luj/z;)Luj/H;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object v1, Luj/X$b$b;->a:Luj/X$b$b;

    .line 51
    .line 52
    invoke-static {v0, p0, v1}, Luj/c;->a(Luj/X;Lxj/g;Luj/X$b;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    sget-object p0, Lvj/t$a;->NOT_NULL:Lvj/t$a;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3
    sget-object p0, Lvj/t$a;->UNKNOWN:Lvj/t$a;

    .line 62
    .line 63
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lvj/t$a;
    .locals 1

    .line 1
    const-class v0, Lvj/t$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lvj/t$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lvj/t$a;
    .locals 1

    .line 1
    sget-object v0, Lvj/t$a;->$VALUES:[Lvj/t$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lvj/t$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract a(Luj/o0;)Lvj/t$a;
.end method
