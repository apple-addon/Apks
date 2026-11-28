package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f58924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f58926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f58927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f58928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f58929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EnumC5003a f58930j;

    public i(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String prettyPrintIndent, boolean z15, String classDiscriminator, boolean z16, EnumC5003a classDiscriminatorMode) {
        kotlin.jvm.internal.l.g(prettyPrintIndent, "prettyPrintIndent");
        kotlin.jvm.internal.l.g(classDiscriminator, "classDiscriminator");
        kotlin.jvm.internal.l.g(classDiscriminatorMode, "classDiscriminatorMode");
        this.f58921a = z10;
        this.f58922b = z11;
        this.f58923c = z12;
        this.f58924d = z13;
        this.f58925e = z14;
        this.f58926f = prettyPrintIndent;
        this.f58927g = z15;
        this.f58928h = classDiscriminator;
        this.f58929i = z16;
        this.f58930j = classDiscriminatorMode;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f58921a + ", ignoreUnknownKeys=" + this.f58922b + ", isLenient=" + this.f58923c + ", allowStructuredMapKeys=false, prettyPrint=" + this.f58924d + ", explicitNulls=" + this.f58925e + ", prettyPrintIndent='" + this.f58926f + "', coerceInputValues=" + this.f58927g + ", useArrayPolymorphism=false, classDiscriminator='" + this.f58928h + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f58929i + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + this.f58930j + ')';
    }
}
