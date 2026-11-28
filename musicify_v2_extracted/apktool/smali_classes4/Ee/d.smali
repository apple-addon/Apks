.class public final LEe/d;
.super Lke/f;
.source "MusicApp"


# static fields
.field public static final m:Lke/a;


# instance fields
.field public final l:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lke/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LEe/b;

    .line 7
    .line 8
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lke/a;

    .line 12
    .line 13
    const-string v3, "Auth.Api.Identity.CredentialSaving.API"

    .line 14
    .line 15
    invoke-direct {v2, v3, v1, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, LEe/d;->m:Lke/a;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroidx/credentials/playservices/HiddenActivity;LXd/j;)V
    .locals 6

    .line 1
    sget-object v5, Lke/f$a;->c:Lke/f$a;

    .line 2
    .line 3
    sget-object v3, LEe/d;->m:Lke/a;

    .line 4
    .line 5
    move-object v2, p1

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v4, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LEe/o;->a()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    iput-object p0, v0, LEe/d;->l:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method
