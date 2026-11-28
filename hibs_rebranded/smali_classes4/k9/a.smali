.class public Lk9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lk9/n;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lk9/a;->a:Ljava/lang/String;

    .line 3
    new-instance p1, Lk9/n;

    invoke-direct {p1}, Lk9/n;-><init>()V

    iput-object p1, p0, Lk9/a;->b:Lk9/n;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lk9/n;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lk9/a;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lk9/a;->b:Lk9/n;

    return-void
.end method


# virtual methods
.method public a()Lk9/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/a;->b:Lk9/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Lk9/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/a;->b:Lk9/n;

    .line 2
    .line 3
    return-void
.end method

.method public clone()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lk9/a;

    .line 6
    .line 7
    iget-object v1, p0, Lk9/a;->b:Lk9/n;

    .line 8
    .line 9
    invoke-virtual {v1}, Lk9/n;->clone()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lk9/n;

    .line 14
    .line 15
    iput-object v1, v0, Lk9/a;->b:Lk9/n;

    .line 16
    .line 17
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
