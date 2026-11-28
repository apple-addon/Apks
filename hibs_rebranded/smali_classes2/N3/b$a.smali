.class public LN3/b$a;
.super LY3/M;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "Ljavax/xml/datatype/XMLGregorianCalendar;",
        ">;",
        "LW3/j;"
    }
.end annotation


# static fields
.field public static final d:LN3/b$a;


# instance fields
.field public final c:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LN3/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN3/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN3/b$a;->d:LN3/b$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, LY3/h;->f:LY3/h;

    invoke-direct {p0, v0}, LN3/b$a;-><init>(LG3/o;)V

    return-void
.end method

.method public constructor <init>(LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;)V"
        }
    .end annotation

    .line 2
    const-class v0, Ljavax/xml/datatype/XMLGregorianCalendar;

    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 3
    iput-object p1, p0, LN3/b$a;->c:LG3/o;

    return-void
.end method


# virtual methods
.method public A(LG3/E;Ljavax/xml/datatype/XMLGregorianCalendar;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LN3/b$a;->c:LG3/o;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LN3/b$a;->z(Ljavax/xml/datatype/XMLGregorianCalendar;)Ljava/util/Calendar;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public B(Ljavax/xml/datatype/XMLGregorianCalendar;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN3/b$a;->c:LG3/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN3/b$a;->z(Ljavax/xml/datatype/XMLGregorianCalendar;)Ljava/util/Calendar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public C(Ljavax/xml/datatype/XMLGregorianCalendar;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN3/b$a;->c:LG3/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN3/b$a;->z(Ljavax/xml/datatype/XMLGregorianCalendar;)Ljava/util/Calendar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2, p3, p4}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p2, p0, LN3/b$a;->c:LG3/o;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p2, p1, v0}, LG3/o;->acceptJsonFormatVisitor(LQ3/g;LG3/j;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN3/b$a;->c:LG3/o;

    .line 2
    .line 3
    invoke-virtual {p1, v0, p2}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, LN3/b$a;->c:LG3/o;

    .line 8
    .line 9
    if-eq p1, p2, :cond_0

    .line 10
    .line 11
    new-instance p2, LN3/b$a;

    .line 12
    .line 13
    invoke-direct {p2, p1}, LN3/b$a;-><init>(LG3/o;)V

    .line 14
    .line 15
    .line 16
    return-object p2

    .line 17
    :cond_0
    return-object p0
.end method

.method public getDelegatee()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN3/b$a;->c:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, Ljavax/xml/datatype/XMLGregorianCalendar;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LN3/b$a;->A(LG3/E;Ljavax/xml/datatype/XMLGregorianCalendar;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljavax/xml/datatype/XMLGregorianCalendar;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LN3/b$a;->B(Ljavax/xml/datatype/XMLGregorianCalendar;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljavax/xml/datatype/XMLGregorianCalendar;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LN3/b$a;->C(Ljavax/xml/datatype/XMLGregorianCalendar;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(Ljavax/xml/datatype/XMLGregorianCalendar;)Ljava/util/Calendar;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljavax/xml/datatype/XMLGregorianCalendar;->toGregorianCalendar()Ljava/util/GregorianCalendar;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    return-object p1
.end method
