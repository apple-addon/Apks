.class public LN3/a;
.super LJ3/q$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN3/a$a;
    }
.end annotation


# static fields
.field public static final a:Ljavax/xml/datatype/DatatypeFactory;

.field public static final b:I = 0x1

.field public static final c:I = 0x2

.field public static final d:I = 0x3


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Ljavax/xml/datatype/DatatypeFactory;->newInstance()Ljavax/xml/datatype/DatatypeFactory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LN3/a;->a:Ljavax/xml/datatype/DatatypeFactory;
    :try_end_0
    .catch Ljavax/xml/datatype/DatatypeConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    return-void

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ljava/lang/RuntimeException;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LJ3/q$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public g(LG3/j;LG3/f;LG3/c;)LG3/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/f;",
            "LG3/c;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class p2, Ljavax/xml/namespace/QName;

    .line 6
    .line 7
    if-ne p1, p2, :cond_0

    .line 8
    .line 9
    new-instance p2, LN3/a$a;

    .line 10
    .line 11
    const/4 p3, 0x3

    .line 12
    invoke-direct {p2, p1, p3}, LN3/a$a;-><init>(Ljava/lang/Class;I)V

    .line 13
    .line 14
    .line 15
    return-object p2

    .line 16
    :cond_0
    const-class p2, Ljavax/xml/datatype/XMLGregorianCalendar;

    .line 17
    .line 18
    if-ne p1, p2, :cond_1

    .line 19
    .line 20
    new-instance p2, LN3/a$a;

    .line 21
    .line 22
    const/4 p3, 0x2

    .line 23
    invoke-direct {p2, p1, p3}, LN3/a$a;-><init>(Ljava/lang/Class;I)V

    .line 24
    .line 25
    .line 26
    return-object p2

    .line 27
    :cond_1
    const-class p2, Ljavax/xml/datatype/Duration;

    .line 28
    .line 29
    if-ne p1, p2, :cond_2

    .line 30
    .line 31
    new-instance p2, LN3/a$a;

    .line 32
    .line 33
    const/4 p3, 0x1

    .line 34
    invoke-direct {p2, p1, p3}, LN3/a$a;-><init>(Ljava/lang/Class;I)V

    .line 35
    .line 36
    .line 37
    return-object p2

    .line 38
    :cond_2
    const/4 p1, 0x0

    .line 39
    return-object p1
.end method
