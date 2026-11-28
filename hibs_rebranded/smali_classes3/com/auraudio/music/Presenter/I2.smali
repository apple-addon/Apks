.class public final synthetic Lcom/auraudio/music/Presenter/I2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->n(Lokhttp3/ResponseBody;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
