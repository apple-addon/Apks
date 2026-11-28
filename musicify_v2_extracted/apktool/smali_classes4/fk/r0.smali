.class public final Lfk/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lai/v;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lfk/r0;

.field public static final b:Lfk/F;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfk/r0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfk/r0;->a:Lfk/r0;

    .line 7
    .line 8
    sget-object v0, Lfk/k;->a:Lfk/k;

    .line 9
    .line 10
    const-string v1, "kotlin.UByte"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/measurement/j2;->b(Lbk/c;Ljava/lang/String;)Lfk/F;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lfk/r0;->b:Lfk/F;

    .line 17
    .line 18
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
    sget-object p0, Lfk/r0;->b:Lfk/F;

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lek/c;->s0(Ldk/e;)Lek/c;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Lek/c;->A0()B

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    new-instance p1, Lai/v;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lai/v;-><init>(B)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lfk/r0;->b:Lfk/F;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lai/v;

    .line 2
    .line 3
    iget-byte p0, p2, Lai/v;->a:B

    .line 4
    .line 5
    const-string p2, "encoder"

    .line 6
    .line 7
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object p2, Lfk/r0;->b:Lfk/F;

    .line 11
    .line 12
    invoke-interface {p1, p2}, Lek/d;->H(Ldk/e;)Lek/d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1, p0}, Lek/d;->w(B)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
