.class public final Lwa/D;
.super Lja/c;
.source "SourceFile"


# static fields
.field public static final a:Lja/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lwa/D;

    .line 2
    .line 3
    invoke-direct {v0}, Lwa/D;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lwa/D;->a:Lja/c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 1

    .line 1
    sget-object v0, Lsa/e;->b:Lsa/e;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
