.class public final LYj/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Q:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LPj/c;

.field public final b:Lkotlin/jvm/internal/k;

.field public final c:Lkotlin/jvm/internal/k;


# direct methods
.method public constructor <init>(LPj/c;Loi/q;Loi/q;LPj/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LYj/c;->a:LPj/c;

    .line 5
    .line 6
    check-cast p2, Lkotlin/jvm/internal/k;

    .line 7
    .line 8
    iput-object p2, p0, LYj/c;->b:Lkotlin/jvm/internal/k;

    .line 9
    .line 10
    check-cast p3, Lkotlin/jvm/internal/k;

    .line 11
    .line 12
    iput-object p3, p0, LYj/c;->c:Lkotlin/jvm/internal/k;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Loi/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/q<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LYj/c;->c:Lkotlin/jvm/internal/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Loi/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/q<",
            "Ljava/lang/Object;",
            "LYj/f<",
            "*>;",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LYj/c;->b:Lkotlin/jvm/internal/k;

    .line 2
    .line 3
    return-object p0
.end method
