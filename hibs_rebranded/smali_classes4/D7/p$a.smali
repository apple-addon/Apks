.class public LD7/p$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD7/p$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD7/p;-><init>(Lr7/y;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/y;

.field public final synthetic b:LD7/p;


# direct methods
.method public constructor <init>(LD7/p;Lr7/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/p$a;->b:LD7/p;

    .line 2
    .line 3
    iput-object p2, p0, LD7/p$a;->a:Lr7/y;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LD7/p$a;->a:Lr7/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ljava/lang/Runnable;J)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LD7/p$a;->a:Lr7/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lr7/y;->e0(Ljava/lang/Runnable;J)Lu7/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    check-cast p1, Lu7/a;

    .line 5
    .line 6
    invoke-interface {p1}, Lu7/a;->cancel()Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
