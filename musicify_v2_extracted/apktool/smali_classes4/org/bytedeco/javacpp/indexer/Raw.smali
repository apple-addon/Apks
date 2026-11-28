.class abstract Lorg/bytedeco/javacpp/indexer/Raw;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field static final INSTANCE:Lorg/bytedeco/javacpp/indexer/Raw;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;->isAvailable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;

    .line 8
    .line 9
    invoke-direct {v0}, Lorg/bytedeco/javacpp/indexer/UnsafeRaw;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lorg/bytedeco/javacpp/indexer/Raw;->INSTANCE:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    sput-object v0, Lorg/bytedeco/javacpp/indexer/Raw;->INSTANCE:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 17
    .line 18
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

.method public static getInstance()Lorg/bytedeco/javacpp/indexer/Raw;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/Raw;->INSTANCE:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public abstract getBoolean(J)Z
.end method

.method public abstract getBoolean([BJ)Z
.end method

.method public abstract getByte(J)B
.end method

.method public abstract getByte([BJ)B
.end method

.method public abstract getChar(J)C
.end method

.method public abstract getChar([BJ)C
.end method

.method public abstract getDouble(J)D
.end method

.method public abstract getDouble([BJ)D
.end method

.method public abstract getFloat(J)F
.end method

.method public abstract getFloat([BJ)F
.end method

.method public abstract getInt(J)I
.end method

.method public abstract getInt([BJ)I
.end method

.method public abstract getLong(J)J
.end method

.method public abstract getLong([BJ)J
.end method

.method public abstract getShort(J)S
.end method

.method public abstract getShort([BJ)S
.end method

.method public abstract putBoolean(JZ)V
.end method

.method public abstract putBoolean([BJZ)V
.end method

.method public abstract putByte(JB)V
.end method

.method public abstract putByte([BJB)V
.end method

.method public abstract putChar(JC)V
.end method

.method public abstract putChar([BJC)V
.end method

.method public abstract putDouble(JD)V
.end method

.method public abstract putDouble([BJD)V
.end method

.method public abstract putFloat(JF)V
.end method

.method public abstract putFloat([BJF)V
.end method

.method public abstract putInt(JI)V
.end method

.method public abstract putInt([BJI)V
.end method

.method public abstract putLong(JJ)V
.end method

.method public abstract putLong([BJJ)V
.end method

.method public abstract putShort(JS)V
.end method

.method public abstract putShort([BJS)V
.end method
