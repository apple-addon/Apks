.class public LO3/D$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO3/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO3/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:LZ3/n;

.field public final b:LZ3/m;


# direct methods
.method public constructor <init>(LZ3/n;LZ3/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/D$a;->a:LZ3/n;

    .line 5
    .line 6
    iput-object p2, p0, LO3/D$a;->b:LZ3/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/reflect/Type;)LG3/j;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/D$a;->a:LZ3/n;

    .line 2
    .line 3
    iget-object v1, p0, LO3/D$a;->b:LZ3/m;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LZ3/n;->b0(Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
