package p660gk;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: gk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18814i {

    /* JADX INFO: renamed from: a */
    public final boolean f60481a;

    /* JADX INFO: renamed from: b */
    public final boolean f60482b;

    /* JADX INFO: renamed from: c */
    public final boolean f60483c;

    /* JADX INFO: renamed from: d */
    public final boolean f60484d;

    /* JADX INFO: renamed from: e */
    public final boolean f60485e;

    /* JADX INFO: renamed from: f */
    public final String f60486f;

    /* JADX INFO: renamed from: g */
    public final boolean f60487g;

    /* JADX INFO: renamed from: h */
    public final String f60488h;

    /* JADX INFO: renamed from: i */
    public final boolean f60489i;

    /* JADX INFO: renamed from: j */
    public final EnumC18806a f60490j;

    public C18814i(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String prettyPrintIndent, boolean z15, String classDiscriminator, boolean z16, EnumC18806a classDiscriminatorMode) {
        C19981l.m26525g(prettyPrintIndent, "prettyPrintIndent");
        C19981l.m26525g(classDiscriminator, "classDiscriminator");
        C19981l.m26525g(classDiscriminatorMode, "classDiscriminatorMode");
        this.f60481a = z10;
        this.f60482b = z11;
        this.f60483c = z12;
        this.f60484d = z13;
        this.f60485e = z14;
        this.f60486f = prettyPrintIndent;
        this.f60487g = z15;
        this.f60488h = classDiscriminator;
        this.f60489i = z16;
        this.f60490j = classDiscriminatorMode;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f60481a + ", ignoreUnknownKeys=" + this.f60482b + ", isLenient=" + this.f60483c + ", allowStructuredMapKeys=false, prettyPrint=" + this.f60484d + ", explicitNulls=" + this.f60485e + ", prettyPrintIndent='" + this.f60486f + "', coerceInputValues=" + this.f60487g + ", useArrayPolymorphism=false, classDiscriminator='" + this.f60488h + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f60489i + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + this.f60490j + ')';
    }
}
