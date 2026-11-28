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
    public final java.lang.String f58926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f58927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f58928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f58929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final gk.EnumC5003a f58930j;

    public i(boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, java.lang.String r7, boolean r8, java.lang.String r9, boolean r10, gk.EnumC5003a r11) {
            r1 = this;
            java.lang.String r0 = "prettyPrintIndent"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "classDiscriminator"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "classDiscriminatorMode"
            kotlin.jvm.internal.l.g(r11, r0)
            r1.<init>()
            r1.f58921a = r2
            r1.f58922b = r3
            r1.f58923c = r4
            r1.f58924d = r5
            r1.f58925e = r6
            r1.f58926f = r7
            r1.f58927g = r8
            r1.f58928h = r9
            r1.f58929i = r10
            r1.f58930j = r11
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JsonConfiguration(encodeDefaults="
            r0.<init>(r1)
            boolean r1 = r2.f58921a
            r0.append(r1)
            java.lang.String r1 = ", ignoreUnknownKeys="
            r0.append(r1)
            boolean r1 = r2.f58922b
            r0.append(r1)
            java.lang.String r1 = ", isLenient="
            r0.append(r1)
            boolean r1 = r2.f58923c
            r0.append(r1)
            java.lang.String r1 = ", allowStructuredMapKeys=false, prettyPrint="
            r0.append(r1)
            boolean r1 = r2.f58924d
            r0.append(r1)
            java.lang.String r1 = ", explicitNulls="
            r0.append(r1)
            boolean r1 = r2.f58925e
            r0.append(r1)
            java.lang.String r1 = ", prettyPrintIndent='"
            r0.append(r1)
            java.lang.String r1 = r2.f58926f
            r0.append(r1)
            java.lang.String r1 = "', coerceInputValues="
            r0.append(r1)
            boolean r1 = r2.f58927g
            r0.append(r1)
            java.lang.String r1 = ", useArrayPolymorphism=false, classDiscriminator='"
            r0.append(r1)
            java.lang.String r1 = r2.f58928h
            r0.append(r1)
            java.lang.String r1 = "', allowSpecialFloatingPointValues=false, useAlternativeNames="
            r0.append(r1)
            boolean r1 = r2.f58929i
            r0.append(r1)
            java.lang.String r1 = ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode="
            r0.append(r1)
            gk.a r2 = r2.f58930j
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
