.class public LO6/k$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/k;->s(ILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:LO6/k;


# direct methods
.method public constructor <init>(LO6/k;Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO6/k$b;->c:LO6/k;

    .line 2
    .line 3
    iput-object p2, p0, LO6/k$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, LO6/k$b;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, LO6/k$b;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LO6/k$b;->c:LO6/k;

    .line 10
    .line 11
    invoke-static {p1}, LO6/k;->k(LO6/k;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget p3, p0, LO6/k$b;->b:I

    .line 16
    .line 17
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LE4/g;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, LE4/g;->k(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LO6/k$b;->c:LO6/k;

    .line 27
    .line 28
    iget p2, p0, LO6/k$b;->b:I

    .line 29
    .line 30
    invoke-static {p1, p2}, LO6/k;->o(LO6/k;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1, p0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->removeGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
