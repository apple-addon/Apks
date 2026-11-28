.class public LM6/d$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/d$g;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/d$g;


# direct methods
.method public constructor <init>(LM6/d$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/d$g$a;->a:LM6/d$g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/d$g$a;->a:LM6/d$g;

    .line 2
    .line 3
    iget-object v0, v0, LM6/d$g;->a:LM6/d;

    .line 4
    .line 5
    invoke-virtual {v0}, LM6/d;->p2()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
