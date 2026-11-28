.class public final Lw1/D$k;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw1/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lw1/l;",
        "Lw1/l;",
        "Lw1/l;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lw1/D$k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw1/D$k;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw1/D$k;->a:Lw1/D$k;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lw1/l;

    .line 2
    .line 3
    check-cast p2, Lw1/l;

    .line 4
    .line 5
    iget p0, p2, Lw1/l;->a:I

    .line 6
    .line 7
    return-object p1
.end method
