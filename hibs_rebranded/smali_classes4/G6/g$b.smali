.class public LG6/g$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG6/g$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/g;->c(LG6/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LG6/i;

.field public final synthetic b:LG6/g;


# direct methods
.method public constructor <init>(LG6/g;LG6/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG6/g$b;->b:LG6/g;

    .line 2
    .line 3
    iput-object p2, p0, LG6/g$b;->a:LG6/i;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, LG6/g$b;->a:LG6/i;

    .line 2
    .line 3
    invoke-virtual {p1}, LG6/i;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
