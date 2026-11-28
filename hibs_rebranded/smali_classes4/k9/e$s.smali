.class public Lk9/e$s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->renameTo(Ljavax/mail/Folder;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lk9/e;

.field public final synthetic b:Ljavax/mail/Folder;


# direct methods
.method public constructor <init>(Lk9/e;Ljavax/mail/Folder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/e$s;->a:Lk9/e;

    .line 2
    .line 3
    iput-object p2, p0, Lk9/e$s;->b:Ljavax/mail/Folder;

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
    iget-object v0, p0, Lk9/e$s;->a:Lk9/e;

    .line 2
    .line 3
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lk9/e$s;->b:Ljavax/mail/Folder;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljavax/mail/Folder;->getFullName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1, v0, v1}, Ll9/i;->B0(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    return-object p1
.end method
