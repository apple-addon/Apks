.class public final Lfk/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# static fields
.field public static final a:Lfk/X;

.field public static final b:Lfk/W;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfk/X;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfk/X;->a:Lfk/X;

    .line 7
    .line 8
    sget-object v0, Lfk/W;->a:Lfk/W;

    .line 9
    .line 10
    sput-object v0, Lfk/X;->b:Lfk/W;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lbk/i;

    .line 7
    .line 8
    const-string p1, "\'kotlin.Nothing\' does not have instances"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lfk/X;->b:Lfk/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/Void;

    .line 2
    .line 3
    const-string p0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "value"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p0, Lbk/i;

    .line 14
    .line 15
    const-string p1, "\'kotlin.Nothing\' cannot be serialized"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method
