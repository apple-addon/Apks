.class public LG9/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL9/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG9/c;->q(Ljava/lang/Class;Ljava/lang/String;)LG9/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LL9/d<",
        "TT;",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LG9/c;


# direct methods
.method public constructor <init>(LG9/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG9/c$a;->b:LG9/c;

    .line 2
    .line 3
    iput-object p2, p0, LG9/c$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG9/c$a;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p1, p0, LG9/c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method
