.class public final Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/nimbusds/jose/JWSSignerOption;


# annotations
.annotation runtime Lrd/b;
.end annotation


# static fields
.field private static final SINGLETON:Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;->SINGLETON:Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;
    .locals 1

    .line 1
    sget-object v0, Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;->SINGLETON:Lcom/nimbusds/jose/crypto/opts/UserAuthenticationRequired;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "UserAuthenticationRequired"

    .line 2
    .line 3
    return-object v0
.end method
