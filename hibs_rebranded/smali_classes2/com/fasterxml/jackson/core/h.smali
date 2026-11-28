.class public Lcom/fasterxml/jackson/core/h;
.super Lcom/fasterxml/jackson/core/n;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x7bL


# instance fields
.field public transient b:Lcom/fasterxml/jackson/core/i;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/fasterxml/jackson/core/n;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/i;)V
    .locals 1

    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/fasterxml/jackson/core/n;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V

    .line 7
    iput-object p2, p0, Lcom/fasterxml/jackson/core/h;->b:Lcom/fasterxml/jackson/core/i;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0, p2}, Lcom/fasterxml/jackson/core/n;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/fasterxml/jackson/core/i;)V
    .locals 1

    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, p1, v0, p2}, Lcom/fasterxml/jackson/core/n;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V

    .line 9
    iput-object p3, p0, Lcom/fasterxml/jackson/core/h;->b:Lcom/fasterxml/jackson/core/i;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/fasterxml/jackson/core/n;-><init>(Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;Lcom/fasterxml/jackson/core/i;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lcom/fasterxml/jackson/core/n;-><init>(Ljava/lang/Throwable;)V

    .line 5
    iput-object p2, p0, Lcom/fasterxml/jackson/core/h;->b:Lcom/fasterxml/jackson/core/i;

    return-void
.end method


# virtual methods
.method public bridge synthetic e()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/h;->f()Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f()Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Lcom/fasterxml/jackson/core/i;)Lcom/fasterxml/jackson/core/h;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    return-object p0
.end method
