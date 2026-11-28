.class public LM6/K0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM6/K0$p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/K0;->h2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/K0;


# direct methods
.method public constructor <init>(LM6/K0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K0$i;->a:LM6/K0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/K0$i;->a:LM6/K0;

    .line 2
    .line 3
    invoke-static {p1}, LM6/K0;->S1(LM6/K0;)Lt5/z;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p2}, Lt5/z;->onClickAlreadyFindItemView(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
