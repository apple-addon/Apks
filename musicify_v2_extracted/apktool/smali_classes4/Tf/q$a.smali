.class public final LTf/q$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/q$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTf/q;->a(Ljava/lang/String;)LTf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTf/q$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LTf/q;Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, LTf/p;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LTf/p;-><init>(LTf/q$a;LTf/q;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
