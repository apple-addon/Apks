.class public final synthetic LN1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/D;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/a;->a:Lkotlin/jvm/internal/D;

    .line 5
    .line 6
    iput p2, p0, LN1/a;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, LN1/b;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, LN1/a;->a:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iget v2, v1, Lkotlin/jvm/internal/D;->a:I

    .line 6
    .line 7
    add-int/lit8 v3, v2, 0x1

    .line 8
    .line 9
    iput v3, v1, Lkotlin/jvm/internal/D;->a:I

    .line 10
    .line 11
    iget p0, p0, LN1/a;->b:I

    .line 12
    .line 13
    rem-int/2addr v2, p0

    .line 14
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/lang/String;

    .line 19
    .line 20
    return-object p0
.end method
