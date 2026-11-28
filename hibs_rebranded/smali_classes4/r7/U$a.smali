.class public Lr7/U$a;
.super Lr7/U$q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lr7/U;


# direct methods
.method public constructor <init>(Lr7/U;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/U$a;->b:Lr7/U;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lr7/U$q;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lr7/I;Lr7/G;)Lr7/U$q;
    .locals 0

    .line 1
    iget-object p1, p0, Lr7/U$a;->b:Lr7/U;

    .line 2
    .line 3
    invoke-static {p1}, Lr7/U;->a(Lr7/U;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p2
.end method
