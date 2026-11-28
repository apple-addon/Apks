.class public final synthetic Lׅ/ec2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/location/Geocoder$GeocodeListener;


# instance fields
.field public final synthetic В:Lru/rustore/sdk/reactive/single/SingleEmitter;


# direct methods
.method public synthetic constructor <init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ec2;->В:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onGeocode(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec2;->В:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/l4;->a(Lru/rustore/sdk/reactive/single/SingleEmitter;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
