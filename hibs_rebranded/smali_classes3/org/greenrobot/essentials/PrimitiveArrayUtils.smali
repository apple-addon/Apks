.class public abstract Lorg/greenrobot/essentials/PrimitiveArrayUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/greenrobot/essentials/PrimitiveArrayUtils$SafeImpl;,
        Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;
    }
.end annotation


# static fields
.field private static final instanceSafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

.field private static volatile instanceUnsafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils$SafeImpl;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$SafeImpl;-><init>(Lorg/greenrobot/essentials/PrimitiveArrayUtils$1;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceSafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lorg/greenrobot/essentials/PrimitiveArrayUtils;
    .locals 1

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceUnsafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceSafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 6
    .line 7
    :cond_0
    return-object v0
.end method

.method public static getInstanceSafe()Lorg/greenrobot/essentials/PrimitiveArrayUtils;
    .locals 1

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceSafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 2
    .line 3
    return-object v0
.end method

.method public static initUnsafeInstance()Z
    .locals 4

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceUnsafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;->access$100()Lsun/misc/Unsafe;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const-class v0, Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    sget-object v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceUnsafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    return v2

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    :try_start_1
    new-instance v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v1, v3}, Lorg/greenrobot/essentials/PrimitiveArrayUtils$UnsafeImpl;-><init>(Lorg/greenrobot/essentials/PrimitiveArrayUtils$1;)V

    .line 27
    .line 28
    .line 29
    sput-object v1, Lorg/greenrobot/essentials/PrimitiveArrayUtils;->instanceUnsafe:Lorg/greenrobot/essentials/PrimitiveArrayUtils;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    .line 31
    :try_start_2
    monitor-exit v0

    .line 32
    return v2

    .line 33
    :catchall_1
    monitor-exit v0

    .line 34
    goto :goto_1

    .line 35
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw v1

    .line 37
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 38
    return v0
.end method


# virtual methods
.method public abstract getIntBE([BI)I
.end method

.method public abstract getIntLE([BI)I
.end method

.method public abstract getIntLE([CI)I
.end method

.method public abstract getLongBE([BI)J
.end method

.method public abstract getLongLE([BI)J
.end method
