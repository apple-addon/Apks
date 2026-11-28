.class public Lw7/i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/i;->f(Lv7/m;Lr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ls7/a;

.field public final synthetic b:Lw7/i;


# direct methods
.method public constructor <init>(Lw7/i;Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/i$b;->b:Lw7/i;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/i$b;->a:Ls7/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/i$b;->a:Ls7/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
