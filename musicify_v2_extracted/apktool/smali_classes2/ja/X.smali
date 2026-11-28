.class public final synthetic Lja/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:LY9/i;


# direct methods
.method public synthetic constructor <init>(LY9/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lja/X;->a:LY9/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lja/X;->a:LY9/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY9/i;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    return-object p0
.end method
