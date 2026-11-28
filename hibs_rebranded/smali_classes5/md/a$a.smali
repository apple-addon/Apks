.class public abstract Lmd/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lmd/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lmd/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lmd/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:Lmd/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lmd/a$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public b:Lmd/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lmd/a$a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lmd/a$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmd/a$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lmd/a$a;->a:Lmd/a$a;

    .line 3
    iput-object p0, p1, Lmd/a$a;->b:Lmd/a$a;

    return-void
.end method


# virtual methods
.method public a()Lmd/a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lmd/a$a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lmd/a$a;->a:Lmd/a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lmd/a$a;->a:Lmd/a$a;

    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic next()Lmd/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lmd/a$a;->a()Lmd/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lmd/a$a;->b:Lmd/a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lmd/a$a;->a:Lmd/a$a;

    .line 6
    .line 7
    iput-object v1, v0, Lmd/a$a;->a:Lmd/a$a;

    .line 8
    .line 9
    iget-object v1, p0, Lmd/a$a;->a:Lmd/a$a;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iput-object v0, v1, Lmd/a$a;->b:Lmd/a$a;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lmd/a$a;->a:Lmd/a$a;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, v0, Lmd/a$a;->b:Lmd/a$a;

    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method
