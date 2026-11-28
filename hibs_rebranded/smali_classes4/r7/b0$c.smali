.class public final Lr7/b0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/L;


# direct methods
.method public constructor <init>(Lr7/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b0$c;->a:Lr7/L;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/b0$c;->a:Lr7/L;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Lr7/L;->write(Lr7/G;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-lez p2, :cond_0

    .line 11
    .line 12
    invoke-interface {p1}, Lr7/I;->pause()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
