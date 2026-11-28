.class public LLb/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/Q;


# instance fields
.field public a:Ljava/lang/String;

.field public b:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLb/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, LLb/j;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LLb/P;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/P;->getAttributes()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget v0, p0, LLb/j;->b:I

    .line 6
    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method
