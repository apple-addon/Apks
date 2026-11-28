.class public LD7/e$b;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD7/e;->c()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LD7/e;


# direct methods
.method public constructor <init>(LD7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/e$b;->a:LD7/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, LD7/e$b;->a:LD7/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LD7/e;->o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
