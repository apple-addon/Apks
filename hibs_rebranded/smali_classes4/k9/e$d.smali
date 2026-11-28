.class public Lk9/e$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->Q(Ljavax/mail/Quota;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lk9/e;

.field public final synthetic b:Ljavax/mail/Quota;


# direct methods
.method public constructor <init>(Lk9/e;Ljavax/mail/Quota;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/e$d;->a:Lk9/e;

    .line 2
    .line 3
    iput-object p2, p0, Lk9/e$d;->b:Ljavax/mail/Quota;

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
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e$d;->b:Ljavax/mail/Quota;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ll9/i;->J0(Ljavax/mail/Quota;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method
