.class public final Lcom/google/protobuf/q$f;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# static fields
.field public static final e:Lcom/google/protobuf/q$f$a;


# instance fields
.field public final a:I

.field public final b:Lcom/google/protobuf/p$d;

.field public final c:Ljava/lang/String;

.field public final d:Lcom/google/protobuf/q$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/q$f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/protobuf/q$f;->e:Lcom/google/protobuf/q$f$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/google/protobuf/p$d;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$e;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    iput p4, p0, Lcom/google/protobuf/q$f;->a:I

    .line 3
    iput-object p1, p0, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 4
    iput-object p3, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 5
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object p3, p3, Lcom/google/protobuf/q$e;->b:Ljava/lang/String;

    .line 7
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p3, 0x2e

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/google/protobuf/p$d;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/q$f;->c:Ljava/lang/String;

    .line 8
    iget-object p1, p2, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 9
    invoke-virtual {p1, p0}, Lcom/google/protobuf/q$c;->b(Lcom/google/protobuf/q$i;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/protobuf/q$e;Ljava/lang/Integer;)V
    .locals 2

    .line 10
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "UNKNOWN_ENUM_VALUE_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    iget-object v1, p1, Lcom/google/protobuf/q$e;->a:Lcom/google/protobuf/p$b;

    .line 13
    invoke-virtual {v1}, Lcom/google/protobuf/p$b;->getName()Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "_"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 15
    sget-object v1, Lcom/google/protobuf/p$d;->f:Lcom/google/protobuf/p$d;

    invoke-virtual {v1}, Lcom/google/protobuf/p$d;->c()Lcom/google/protobuf/p$d$b;

    move-result-object v1

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iput-object v0, v1, Lcom/google/protobuf/p$d$b;->b:Ljava/io/Serializable;

    .line 18
    iget v0, v1, Lcom/google/protobuf/p$d$b;->a:I

    or-int/lit8 v0, v0, 0x1

    iput v0, v1, Lcom/google/protobuf/p$d$b;->a:I

    .line 19
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    .line 21
    iput p2, v1, Lcom/google/protobuf/p$d$b;->c:I

    .line 22
    iget p2, v1, Lcom/google/protobuf/p$d$b;->a:I

    or-int/lit8 p2, p2, 0x2

    iput p2, v1, Lcom/google/protobuf/p$d$b;->a:I

    .line 23
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 24
    invoke-virtual {v1}, Lcom/google/protobuf/p$d$b;->a()Lcom/google/protobuf/p$d;

    move-result-object p2

    .line 25
    invoke-virtual {p2}, Lcom/google/protobuf/p$d;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    .line 26
    iput v0, p0, Lcom/google/protobuf/q$f;->a:I

    .line 27
    iput-object p2, p0, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 28
    iput-object p1, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p1, p1, Lcom/google/protobuf/q$e;->b:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2e

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/google/protobuf/p$d;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/q$f;->c:Ljava/lang/String;

    return-void

    .line 30
    :cond_0
    invoke-static {p2}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$e;->c:Lcom/google/protobuf/q$h;

    .line 4
    .line 5
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$f;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$d;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getNumber()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/protobuf/p$d;->c:I

    .line 4
    .line 5
    return p0
.end method

.method public final n()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$d;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
