.class public final Lׅ/q30;
.super Lׅ/w30;
.source "_"

# interfaces
.implements Lׅ/h3;


# instance fields
.field public А:Z


# direct methods
.method public constructor <init>(ZLׅ/k30;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0, p2}, Lׅ/w30;-><init>(ILׅ/k30;)V

    .line 3
    .line 4
    .line 5
    iput-boolean p1, p0, Lׅ/q30;->А:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final X(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/q30;->А:Z

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/w30;->B:Lׅ/k30;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/k30;->А()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    const-class v0, Lׅ/q30;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lkotlin/jvm/internal/ClassReference;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v1, p0, Lׅ/q30;->А:Z

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, " "

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/q30;->А:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/q30;->А:Z

    .line 2
    .line 3
    return v0
.end method
