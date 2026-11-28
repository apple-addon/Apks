.class public final LBd/g$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LBd/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final c:LBd/g$b;


# instance fields
.field public final a:Ljava/lang/reflect/Field;

.field public final b:Ljava/lang/reflect/Field;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LBd/g$b;

    .line 2
    .line 3
    invoke-direct {v0}, LBd/g$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LBd/g$b;->c:LBd/g$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Ljava/util/EnumSet;

    .line 5
    .line 6
    invoke-static {v0}, LBd/g$b;->a(Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LBd/g$b;->a:Ljava/lang/reflect/Field;

    .line 11
    .line 12
    const-class v0, Ljava/util/EnumMap;

    .line 13
    .line 14
    invoke-static {v0}, LBd/g$b;->a(Ljava/lang/Class;)Ljava/lang/reflect/Field;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LBd/g$b;->b:Ljava/lang/reflect/Field;

    .line 19
    .line 20
    return-void
.end method

.method public static a(Ljava/lang/Class;)Ljava/lang/reflect/Field;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    array-length v1, p0

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    const-class v4, Ljava/lang/Class;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    if-ge v3, v1, :cond_1

    .line 15
    .line 16
    aget-object v6, p0, v3

    .line 17
    .line 18
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    const-string v8, "elementType"

    .line 23
    .line 24
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    if-eqz v7, :cond_0

    .line 29
    .line 30
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    if-ne v7, v4, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/2addr v3, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v6, v5

    .line 40
    :goto_1
    if-nez v6, :cond_4

    .line 41
    .line 42
    array-length v1, p0

    .line 43
    :goto_2
    if-ge v2, v1, :cond_4

    .line 44
    .line 45
    aget-object v3, p0, v2

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    if-ne v7, v4, :cond_3

    .line 52
    .line 53
    if-eqz v6, :cond_2

    .line 54
    .line 55
    return-object v5

    .line 56
    :cond_2
    move-object v6, v3

    .line 57
    :cond_3
    add-int/2addr v2, v0

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    if-eqz v6, :cond_5

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {v6, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    :catchall_0
    :cond_5
    return-object v6
.end method
