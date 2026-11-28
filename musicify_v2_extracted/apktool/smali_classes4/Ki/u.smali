.class public final LKi/u;
.super LKi/h;
.source "MusicApp"

# interfaces
.implements LUi/h;


# instance fields
.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ldj/f;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LKi/h;-><init>(Ldj/f;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LKi/u;->b:Ljava/lang/Class;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LKi/G;
    .locals 1

    .line 1
    iget-object p0, p0, LKi/u;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, LKi/E;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LKi/E;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    instance-of v0, p0, Ljava/lang/reflect/GenericArrayType;

    .line 16
    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    instance-of v0, p0, Ljava/lang/reflect/WildcardType;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    new-instance v0, LKi/J;

    .line 31
    .line 32
    check-cast p0, Ljava/lang/reflect/WildcardType;

    .line 33
    .line 34
    invoke-direct {v0, p0}, LKi/J;-><init>(Ljava/lang/reflect/WildcardType;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    new-instance v0, LKi/v;

    .line 39
    .line 40
    invoke-direct {v0, p0}, LKi/v;-><init>(Ljava/lang/reflect/Type;)V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_3
    :goto_0
    new-instance v0, LKi/k;

    .line 45
    .line 46
    invoke-direct {v0, p0}, LKi/k;-><init>(Ljava/lang/reflect/Type;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method
