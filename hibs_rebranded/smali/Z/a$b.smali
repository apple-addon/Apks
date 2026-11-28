.class public LZ/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ/a;->a(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ/i$d;

.field public final synthetic b:I

.field public final synthetic c:LZ/a;


# direct methods
.method public constructor <init>(LZ/a;LZ/i$d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ/a$b;->c:LZ/a;

    .line 2
    .line 3
    iput-object p2, p0, LZ/a$b;->a:LZ/i$d;

    .line 4
    .line 5
    iput p3, p0, LZ/a$b;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ/a$b;->a:LZ/i$d;

    .line 2
    .line 3
    iget v1, p0, LZ/a$b;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LZ/i$d;->a(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
