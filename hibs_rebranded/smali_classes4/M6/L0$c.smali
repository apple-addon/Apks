.class public LM6/L0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0;->f2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/L0;


# direct methods
.method public constructor <init>(LM6/L0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L0$c;->a:LM6/L0;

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
    iget-object v0, p0, LM6/L0$c;->a:LM6/L0;

    .line 2
    .line 3
    invoke-static {v0}, LM6/L0;->N1(LM6/L0;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LM6/L0$c;->a:LM6/L0;

    .line 10
    .line 11
    invoke-static {v0}, LM6/L0;->Q1(LM6/L0;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
