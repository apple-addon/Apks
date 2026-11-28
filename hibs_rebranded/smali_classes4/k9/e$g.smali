.class public Lk9/e$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->J(Ljava/lang/String;)[Lk9/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lk9/e;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lk9/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/e$g;->a:Lk9/e;

    .line 2
    .line 3
    iput-object p2, p0, Lk9/e$g;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ll9/i;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e$g;->a:Lk9/e;

    .line 2
    .line 3
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lk9/e$g;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, Ll9/i;->m0(Ljava/lang/String;Ljava/lang/String;)[Lk9/n;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
