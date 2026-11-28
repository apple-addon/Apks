.class public LC7/c$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC7/c$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LC7/c$b;


# direct methods
.method public constructor <init>(LC7/c$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/c$b$a;->a:LC7/c$b;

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
    .locals 2

    .line 1
    iget-object v0, p0, LC7/c$b$a;->a:LC7/c$b;

    .line 2
    .line 3
    iget-object v0, v0, LC7/c$b;->a:LC7/c;

    .line 4
    .line 5
    iget-object v1, v0, LC7/c;->f:Lr7/G;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
