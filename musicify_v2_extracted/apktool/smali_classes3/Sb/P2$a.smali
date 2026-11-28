.class public final LSb/P2$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/P2;->a(Ljava/util/List;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/ui/modal/e1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ui/modal/e1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/P2$a;->a:Lcom/apple/android/music/ui/modal/e1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LSb/P2$a;->a:Lcom/apple/android/music/ui/modal/e1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/e1;->f:Loi/l;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/e1;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
