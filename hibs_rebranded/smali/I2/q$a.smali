.class public LI2/q$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/q;-><init>(Landroid/content/Context;Le3/g;Le3/l;Le3/m;Le3/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le3/g;

.field public final synthetic b:LI2/q;


# direct methods
.method public constructor <init>(LI2/q;Le3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/q$a;->b:LI2/q;

    .line 2
    .line 3
    iput-object p2, p0, LI2/q$a;->a:Le3/g;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/q$a;->a:Le3/g;

    .line 2
    .line 3
    iget-object v1, p0, LI2/q$a;->b:LI2/q;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Le3/g;->a(Le3/h;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
