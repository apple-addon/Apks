.class public Lw7/o$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/o;->s(Lr7/I;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/G;

.field public final synthetic b:Lw7/o;


# direct methods
.method public constructor <init>(Lw7/o;Lr7/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/o$a;->b:Lw7/o;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/o$a;->a:Lr7/G;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lw7/o$a;->a:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lr7/G;->j(Lr7/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
