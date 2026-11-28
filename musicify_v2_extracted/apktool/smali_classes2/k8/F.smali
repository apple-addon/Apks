.class public final synthetic Lk8/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/p;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/F;->a:Loi/p;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/F;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/F;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lk8/F;->a:Loi/p;

    .line 2
    .line 3
    iget-object v1, p0, Lk8/F;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lk8/F;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
