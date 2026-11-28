.class public final LBa/o$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEa/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LBa/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:[Lorg/reactivestreams/Subscriber;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:[Lorg/reactivestreams/Subscriber;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/reactivestreams/Subscriber<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LBa/o;


# direct methods
.method public constructor <init>(LBa/o;[Lorg/reactivestreams/Subscriber;[Lorg/reactivestreams/Subscriber;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;[",
            "Lorg/reactivestreams/Subscriber<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LBa/o$b;->c:LBa/o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LBa/o$b;->a:[Lorg/reactivestreams/Subscriber;

    .line 7
    .line 8
    iput-object p3, p0, LBa/o$b;->b:[Lorg/reactivestreams/Subscriber;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(ILja/J$c;)V
    .locals 3

    .line 1
    iget-object v0, p0, LBa/o$b;->c:LBa/o;

    .line 2
    .line 3
    iget-object v1, p0, LBa/o$b;->a:[Lorg/reactivestreams/Subscriber;

    .line 4
    .line 5
    iget-object v2, p0, LBa/o$b;->b:[Lorg/reactivestreams/Subscriber;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, v2, p2}, LBa/o;->V(I[Lorg/reactivestreams/Subscriber;[Lorg/reactivestreams/Subscriber;Lja/J$c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
