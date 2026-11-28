.class public final LEa/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEa/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LEa/d$b;

.field public final synthetic b:LEa/d;


# direct methods
.method public constructor <init>(LEa/d;LEa/d$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LEa/d$a;->b:LEa/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LEa/d$a;->a:LEa/d$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, LEa/d$a;->a:LEa/d$b;

    .line 2
    .line 3
    iget-object v1, v0, LEa/d$b;->b:Lsa/g;

    .line 4
    .line 5
    iget-object v2, p0, LEa/d$a;->b:LEa/d;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, LEa/d;->e(Ljava/lang/Runnable;)Loa/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Lsa/g;->a(Loa/c;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
