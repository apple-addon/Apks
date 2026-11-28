.class public final synthetic Lm0/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:Lkotlin/jvm/internal/E;

.field public final synthetic c:Lm0/q;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/m;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/m;->b:Lkotlin/jvm/internal/E;

    .line 7
    .line 8
    iput-object p3, p0, Lm0/m;->c:Lm0/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lm0/m;->a:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/m;->b:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iget-object p0, p0, Lm0/m;->c:Lm0/q;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lm0/q;->g(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
