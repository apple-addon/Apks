.class public final Lxh/o$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/X;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxh/o$c;-><init>(Lxh/o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lxh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxh/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxh/o$c$a;->a:Lxh/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 1

    .line 1
    iget-object p0, p0, Lxh/o$c$a;->a:Lxh/o;

    .line 2
    .line 3
    iget-object v0, p0, Lxh/o;->n:Lxh/o$a;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lxh/o;->f(F)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {v0, p0, p1}, Lxh/o$a;->a(FF)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
