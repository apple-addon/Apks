.class public Lr7/U$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/U$n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lr7/U$n<",
        "Lr7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lr7/U;


# direct methods
.method public constructor <init>(Lr7/U;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/U$g;->a:Lr7/U;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lr7/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lr7/U$g;->b(Lr7/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Lr7/G;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/U$g;->a:Lr7/U;

    .line 2
    .line 3
    invoke-static {v0}, Lr7/U;->a(Lr7/U;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
