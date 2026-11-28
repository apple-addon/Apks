.class public final Lfg/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lfg/a$a;
    }
.end annotation


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Lbg/h;


# direct methods
.method public constructor <init>(Lfg/a$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lfg/a$a;->b:Lfg/e;

    .line 5
    .line 6
    iget-object p1, p1, Lfg/a$a;->f:Lbg/h;

    .line 7
    .line 8
    iput-object p1, p0, Lfg/a;->a:Lbg/h;

    .line 9
    .line 10
    return-void
.end method
