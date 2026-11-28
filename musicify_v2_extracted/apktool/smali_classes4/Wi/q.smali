.class public abstract LWi/q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWi/q$a;,
        LWi/q$b;,
        LWi/q$c;
    }
.end annotation


# static fields
.field public static final a:LWi/q$c;

.field public static final b:LWi/q$c;

.field public static final c:LWi/q$c;

.field public static final d:LWi/q$c;

.field public static final e:LWi/q$c;

.field public static final f:LWi/q$c;

.field public static final g:LWi/q$c;

.field public static final h:LWi/q$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LWi/q$c;

    .line 2
    .line 3
    sget-object v1, Llj/c;->BOOLEAN:Llj/c;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LWi/q;->a:LWi/q$c;

    .line 9
    .line 10
    new-instance v0, LWi/q$c;

    .line 11
    .line 12
    sget-object v1, Llj/c;->CHAR:Llj/c;

    .line 13
    .line 14
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LWi/q;->b:LWi/q$c;

    .line 18
    .line 19
    new-instance v0, LWi/q$c;

    .line 20
    .line 21
    sget-object v1, Llj/c;->BYTE:Llj/c;

    .line 22
    .line 23
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LWi/q;->c:LWi/q$c;

    .line 27
    .line 28
    new-instance v0, LWi/q$c;

    .line 29
    .line 30
    sget-object v1, Llj/c;->SHORT:Llj/c;

    .line 31
    .line 32
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LWi/q;->d:LWi/q$c;

    .line 36
    .line 37
    new-instance v0, LWi/q$c;

    .line 38
    .line 39
    sget-object v1, Llj/c;->INT:Llj/c;

    .line 40
    .line 41
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, LWi/q;->e:LWi/q$c;

    .line 45
    .line 46
    new-instance v0, LWi/q$c;

    .line 47
    .line 48
    sget-object v1, Llj/c;->FLOAT:Llj/c;

    .line 49
    .line 50
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, LWi/q;->f:LWi/q$c;

    .line 54
    .line 55
    new-instance v0, LWi/q$c;

    .line 56
    .line 57
    sget-object v1, Llj/c;->LONG:Llj/c;

    .line 58
    .line 59
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, LWi/q;->g:LWi/q$c;

    .line 63
    .line 64
    new-instance v0, LWi/q$c;

    .line 65
    .line 66
    sget-object v1, Llj/c;->DOUBLE:Llj/c;

    .line 67
    .line 68
    invoke-direct {v0, v1}, LWi/q$c;-><init>(Llj/c;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, LWi/q;->h:LWi/q$c;

    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, LWi/r;->b(LWi/q;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
