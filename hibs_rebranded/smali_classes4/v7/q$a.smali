.class public Lv7/q$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/m$k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/q;->K(Lv7/g$a;Ls7/b;)Lr7/m$k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ls7/b;

.field public final synthetic b:Lv7/q;


# direct methods
.method public constructor <init>(Lv7/q;Ls7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/q$a;->b:Lv7/q;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/q$a;->a:Ls7/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lr7/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/q$a;->a:Ls7/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
