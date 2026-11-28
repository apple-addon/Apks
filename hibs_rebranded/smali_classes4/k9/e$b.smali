.class public Lk9/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->h([Ljavax/mail/Message;)[Lk9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lk9/e;

.field public final synthetic b:Ljavax/mail/Flags;

.field public final synthetic c:Ljava/util/Date;

.field public final synthetic d:Lk9/m;


# direct methods
.method public constructor <init>(Lk9/e;Ljavax/mail/Flags;Ljava/util/Date;Lk9/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/e$b;->a:Lk9/e;

    .line 2
    .line 3
    iput-object p2, p0, Lk9/e$b;->b:Ljavax/mail/Flags;

    .line 4
    .line 5
    iput-object p3, p0, Lk9/e$b;->c:Ljava/util/Date;

    .line 6
    .line 7
    iput-object p4, p0, Lk9/e$b;->d:Lk9/m;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Ll9/i;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e$b;->a:Lk9/e;

    .line 2
    .line 3
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lk9/e$b;->b:Ljavax/mail/Flags;

    .line 6
    .line 7
    iget-object v2, p0, Lk9/e$b;->c:Ljava/util/Date;

    .line 8
    .line 9
    iget-object v3, p0, Lk9/e$b;->d:Lk9/m;

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1, v2, v3}, Ll9/i;->s(Ljava/lang/String;Ljavax/mail/Flags;Ljava/util/Date;Lj9/h;)Lk9/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
