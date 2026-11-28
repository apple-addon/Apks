.class public final Lb0/T1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/T1;->b([Ljava/lang/Object;Loi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb0/T1;

.field public final synthetic b:Loi/l;


# direct methods
.method public constructor <init>(Lb0/T1;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/T1$b;->a:Lb0/T1;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/T1$b;->b:Loi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/T1$b;->a:Lb0/T1;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/T1;->c:LM0/q;

    .line 4
    .line 5
    iget-object p0, p0, Lb0/T1$b;->b:Loi/l;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
