.class public final Lfk/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lfk/B0;


# instance fields
.field public final synthetic a:Lfk/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lfk/Z<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfk/B0;

    .line 2
    .line 3
    invoke-direct {v0}, Lfk/B0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfk/B0;->b:Lfk/B0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lfk/Z;

    .line 5
    .line 6
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lfk/Z;-><init>(Lkotlin/Unit;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lfk/B0;->a:Lfk/Z;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lfk/B0;->a:Lfk/Z;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lfk/Z;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lfk/B0;->a:Lfk/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfk/Z;->getDescriptor()Ldk/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lkotlin/Unit;

    .line 2
    .line 3
    const-string v0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "value"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lfk/B0;->a:Lfk/Z;

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Lfk/Z;->serialize(Lek/d;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
