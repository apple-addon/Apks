.class public Ld9/d$j$b;
.super Lc9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld9/d$j;->y(ZLd9/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ld9/d$j;


# direct methods
.method public varargs constructor <init>(Ld9/d$j;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$j$b;->b:Ld9/d$j;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lc9/f;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld9/d$j$b;->b:Ld9/d$j;

    .line 2
    .line 3
    iget-object v0, v0, Ld9/d$j;->c:Ld9/d;

    .line 4
    .line 5
    invoke-static {v0}, Ld9/d;->C(Ld9/d;)Ld9/d$i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Ld9/d$j$b;->b:Ld9/d$j;

    .line 10
    .line 11
    iget-object v1, v1, Ld9/d$j;->c:Ld9/d;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ld9/d$i;->a(Ld9/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
