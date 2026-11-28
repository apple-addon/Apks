.class public final synthetic Lcom/apple/android/music/listennow/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Z


# direct methods
.method public synthetic constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/listennow/T;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/x0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/listennow/T;->a:Z

    .line 6
    .line 7
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->b(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
