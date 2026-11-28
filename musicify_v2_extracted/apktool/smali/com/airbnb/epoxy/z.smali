.class public final Lcom/airbnb/epoxy/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/A$b;


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/A;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/z;->a:Lcom/airbnb/epoxy/A;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/J;I)V
    .locals 4

    .line 1
    invoke-static {p2, p1}, Lcom/airbnb/epoxy/A;->J(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/airbnb/epoxy/z;->a:Lcom/airbnb/epoxy/A;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/airbnb/epoxy/A;->k:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ge p3, v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 19
    .line 20
    iget-wide v0, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 21
    .line 22
    iget-wide v2, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 23
    .line 24
    cmp-long v0, v0, v2

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 29
    .line 30
    invoke-virtual {p2, p1, p0, v0, p3}, Lcom/airbnb/epoxy/J;->t(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Ljava/util/List;I)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {p2, p1, p0, v0, p3}, Lcom/airbnb/epoxy/J;->t(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Ljava/util/List;I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
