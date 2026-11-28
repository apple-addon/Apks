.class public abstract LK3/x;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/x$b;,
        LK3/x$a;,
        LK3/x$c;
    }
.end annotation


# instance fields
.field public final a:LK3/x;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LK3/x;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/x;->a:LK3/x;

    .line 5
    .line 6
    iput-object p2, p0, LK3/x;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation
.end method
